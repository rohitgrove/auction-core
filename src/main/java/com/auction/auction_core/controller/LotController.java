package com.auction.auction_core.controller;

import com.auction.auction_core.entity.Lot;
import com.auction.auction_core.repository.LotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lots")
public class LotController {

    @Autowired
    private LotRepository lotRepo;

    @GetMapping("/{id}")
    public Lot getLot(@PathVariable UUID id) {
        return lotRepo.findById(id).orElseThrow();
    }
}