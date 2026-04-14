package com.auction.auction_core.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Data
public class IdempotencyId implements Serializable {

    private String key;
    private UUID bidderId;

    public IdempotencyId(String key, UUID bidderId) {
    }
}
