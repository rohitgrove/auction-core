package com.auction.auction_core.service;


import com.auction.auction_core.entity.Bid;
import com.auction.auction_core.entity.Lot;
import com.auction.auction_core.repository.BidRepository;
import com.auction.auction_core.repository.LotRepository;
import com.auction.auction_core.websocket.AuctionEventPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class BidService {

    @Autowired private LotRepository lotRepo;
    @Autowired private BidRepository bidRepo;
    @Autowired private ProxyBidService proxyService;

    @Transactional
    public Bid placeBid(UUID lotId, UUID bidderId, Long amount, Long maxAmount) {

        //  Lock lot
        Lot lot = lotRepo.lockLot(lotId);

        if (!lot.getStatus().equals("open") && !lot.getStatus().equals("closing")) {
            throw new RuntimeException("lot_closed");
        }

        long min = calculateMinBid(lot.getCurrentBid());

        if (amount < min) {
            throw new RuntimeException("below_increment");
        }

        //  Update lot
        lot.setCurrentBid(amount);
        lot.setCurrentWinnerId(bidderId);
        lot.setBidCount(lot.getBidCount() + 1);

        //  Anti-sniping
        if (isNearClosing(lot)) {
            lot.setClosingAt(new Timestamp(
                    lot.getClosingAt().getTime() + 120_000
            ));
            lot.setStatus("open");
        }

        lotRepo.save(lot);

        // Save bid
        Bid bid = new Bid();
        bid.setId(UUID.randomUUID());
        bid.setLotId(lotId);
        bid.setBidderId(bidderId);
        bid.setAmount(amount);
        bid.setMaxAmount(maxAmount);
        bid.setStatus("accepted");
        bid.setPlacedAt(new Timestamp(System.currentTimeMillis()));

        bidRepo.save(bid);

    // WebSocket event (BID_ACCEPTED)

    //  Proxy resolution
        proxyService.resolve(lot);

        return bid;
    }

    private boolean isNearClosing(Lot lot) {
        return lot.getClosingAt().getTime() - System.currentTimeMillis() <= 120_000;
    }

    private long calculateMinBid(long current) {
        if (current < 10000) return current + 500;
        if (current < 50000) return current + 1000;
        if (current < 100000) return current + 2500;
        return current + 5000;
    }
}