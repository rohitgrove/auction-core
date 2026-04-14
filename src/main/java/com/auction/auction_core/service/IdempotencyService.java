package com.auction.auction_core.service;


import com.auction.auction_core.entity.IdempotencyId;
import com.auction.auction_core.entity.IdempotencyKey;
import com.auction.auction_core.repository.IdempotencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class IdempotencyService {

    @Autowired private IdempotencyRepository repo;

    @Transactional
    public void validate(UUID bidderId, String key) {

        if (repo.existsById(new IdempotencyId(key, bidderId))) {
            throw new RuntimeException("duplicate_request");
        }

        IdempotencyKey record = new IdempotencyKey();
        record.setKey(key);
        record.setBidderId(bidderId);
        record.setLocked(true);

        repo.save(record);
    }
}