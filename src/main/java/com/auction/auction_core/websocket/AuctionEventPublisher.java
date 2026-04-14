package com.auction.auction_core.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class AuctionEventPublisher {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    //  BID EVENT
    public void publishBid(UUID auctionId, UUID lotId, Long amount, int bidCount) {

        messagingTemplate.convertAndSend(
                "/topic/auction/" + auctionId,
                (Object) Map.of(
                        "type", "BID_ACCEPTED",
                        "lotId", lotId,
                        "amount", amount,
                        "bidCount", bidCount
                )
        );
    }

    //  ANTI-SNIPE EVENT
    public void publishAntiSnipe(UUID auctionId, UUID lotId, Object closingAt) {

        messagingTemplate.convertAndSend(
                "/topic/auction/" + auctionId,
                (Object) Map.of(
                        "type", "ANTI_SNIPE",
                        "lotId", lotId,
                        "closingAt", closingAt
                )
        );
    }

    //  LOT CLOSED EVENT
    public void publishLotClosed(UUID auctionId, UUID lotId, String status, Long price) {

        messagingTemplate.convertAndSend(
                "/topic/auction/" + auctionId,
                (Object) Map.of(
                        "type", "LOT_CLOSED",
                        "lotId", lotId,
                        "status", status,
                        "price", price
                )
        );
    }
}