package com.auction.auction_core.service;


import com.auction.auction_core.entity.Auction;
import com.auction.auction_core.repository.AuctionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuctionService {

    @Autowired private AuctionRepository repo;

    public Auction open(UUID id) {
        Auction a = repo.findById(id).orElseThrow();
        a.setStatus("live");
        return repo.save(a);
    }

    public Auction close(UUID id) {
        Auction a = repo.findById(id).orElseThrow();
        a.setStatus("closed");
        return repo.save(a);
    }
}