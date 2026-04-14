package com.auction.auction_core.dto;

import lombok.Data;

@Data
public class BidRequest {
    private Long amount;
    private Long maxAmount; // proxy bidding
}