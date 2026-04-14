package com.auction.auction_core.sheduler;


import com.auction.auction_core.service.SettlementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SettlementJob {

    @Autowired
    private SettlementService settlementService;

    @Scheduled(fixedRate = 600000) // every 10 min
    public void processPayments() {

        settlementService.processPendingPayments();
    }
}