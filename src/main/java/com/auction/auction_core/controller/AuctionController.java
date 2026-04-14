package com.auction.auction_core.controller;

import com.auction.auction_core.entity.Auction;
import com.auction.auction_core.service.AuctionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auctions")
public class AuctionController {

    @Autowired
    private AuctionService auctionService;

    @PostMapping("/{id}/open")
    public Auction openAuction(@PathVariable UUID id) {
        return auctionService.open(id);
    }

    @PostMapping("/{id}/close")
    public Auction closeAuction(@PathVariable UUID id) {
        return auctionService.close(id);
    }
}