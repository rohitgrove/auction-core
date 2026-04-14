package com.auction.auction_core.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "bid_idempotency_keys")
@IdClass(IdempotencyId.class)
@Data
public class IdempotencyKey {

    @Id
    private String key;

    @Id
    private UUID bidderId;

    private boolean locked;

    private int responseCode;

    @Column(columnDefinition = "TEXT")
    private String responseBody;
}