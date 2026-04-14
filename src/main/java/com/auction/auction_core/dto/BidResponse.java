package com.auction.auction_core.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Builder
@Getter
@Setter
public class BidResponse {
    private UUID bidId;
    private Long amount;
    private String status;

}