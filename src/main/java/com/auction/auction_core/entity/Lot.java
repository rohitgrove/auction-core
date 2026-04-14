package com.auction.auction_core.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "lots")
@Data
public class Lot {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    private Long currentBid;
    private UUID currentWinnerId;
    private Integer bidCount;

    private String status; // open, closing, sold, passed

    private Timestamp closingAt;

    @Version // optimistic locking (bonus safety)
    private Integer version;
}