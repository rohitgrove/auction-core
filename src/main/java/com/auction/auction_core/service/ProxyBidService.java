package com.auction.auction_core.service;


import com.auction.auction_core.entity.Bid;
import com.auction.auction_core.entity.Lot;
import com.auction.auction_core.repository.BidRepository;
import com.auction.auction_core.repository.LotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ProxyBidService {

    @Autowired private BidRepository bidRepo;
    @Autowired private LotRepository lotRepo;

    public void resolve(Lot lot) {

        while (true) {

            List<Bid> proxies = bidRepo.findActiveProxies(
                    lot.getId(), lot.getCurrentBid()
            );

            if (proxies.isEmpty()) break;

            Bid top = proxies.stream()
                    .max(Comparator.comparing(Bid::getMaxAmount))
                    .orElse(null);

            if (top == null) break;

            long nextBid = calculateNext(lot.getCurrentBid());

            if (nextBid > top.getMaxAmount()) break;

            //  auto increment
            lot.setCurrentBid(nextBid);
            lot.setCurrentWinnerId(top.getBidderId());
            lot.setBidCount(lot.getBidCount() + 1);

            Bid auto = new Bid();
            auto.setId(UUID.randomUUID());
            auto.setLotId(lot.getId());
            auto.setBidderId(top.getBidderId());
            auto.setAmount(nextBid);
            auto.setStatus("auto_increment");

            bidRepo.save(auto);
            lotRepo.save(lot);
        }
    }

    private long calculateNext(long current) {
        return current + 500; // simplified increment
    }
}