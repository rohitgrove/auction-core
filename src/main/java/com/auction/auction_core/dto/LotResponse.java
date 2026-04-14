package com.auction.auction_core.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class LotResponse {
    private UUID lotId;
    private Long currentBid;
    private Integer bidCount;
    private String status;
}