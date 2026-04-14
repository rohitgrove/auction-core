package com.auction.auction_core.controller;


import com.auction.auction_core.dto.BidRequest;
import com.auction.auction_core.dto.BidResponse;
import com.auction.auction_core.entity.Bid;
import com.auction.auction_core.service.BidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lots")
public class BidController {

    @Autowired
    private BidService bidService;

    @PostMapping("/{lotId}/bids")
    public ResponseEntity<?> placeBid(
            @PathVariable UUID lotId,
            @RequestBody BidRequest request,
            @RequestHeader("bidder_id") String bidderHeader
    ) {

        UUID bidderId = UUID.fromString(bidderHeader);

        Bid bid = bidService.placeBid(
                lotId,
                bidderId,
                request.getAmount(),
                request.getMaxAmount()
        );

        return ResponseEntity.ok(
                BidResponse.builder()
                        .bidId(bid.getId())
                        .amount(bid.getAmount())
                        .status(bid.getStatus())
                        .build()
        );
    }
}