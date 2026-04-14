package com.auction.auction_core.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "bids")
@Data
public class Bid {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    private UUID lotId;
    private UUID bidderId;

    private Long amount;

    private Long maxAmount; // proxy bidding

    private String status; // accepted, auto_increment, rejected

    private Timestamp placedAt;
}