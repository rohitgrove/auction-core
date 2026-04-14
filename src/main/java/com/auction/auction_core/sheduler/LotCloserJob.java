package com.auction.auction_core.sheduler;


import com.auction.auction_core.entity.Lot;
import com.auction.auction_core.repository.LotRepository;
import com.auction.auction_core.service.SettlementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class LotCloserJob {

    @Autowired private LotRepository lotRepo;
    @Autowired private SettlementService settlementService;

    @Scheduled(fixedRate = 5000) // every 5 sec
    @Transactional
    public void closeLots() {

        List<Lot> lots = lotRepo.findClosingLots();

        for (Lot lot : lots) {

            if (lot.getCurrentWinnerId() != null) {
                lot.setStatus("sold");

                // trigger settlement
                settlementService.createInvoice(lot);
            } else {
                lot.setStatus("passed");
            }

            lotRepo.save(lot);
        }
    }
}