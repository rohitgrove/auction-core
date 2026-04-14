package com.auction.auction_core.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "bidders")
@Data
public class Bidder {

    @Id
    @Column(columnDefinition = "BINARY(16)")
    private UUID id;

    private String email;

    private String displayName;
}