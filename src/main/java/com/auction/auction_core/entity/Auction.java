package com.auction.auction_core.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "auctions")
@Data
public class Auction {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    private String title;

    private String status; // scheduled, live, closed

    private Timestamp scheduledStart;
    private Timestamp scheduledEnd;
}