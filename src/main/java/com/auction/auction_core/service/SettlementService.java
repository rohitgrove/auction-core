package com.auction.auction_core.service;


import com.auction.auction_core.entity.Lot;
import org.springframework.stereotype.Service;

@Service
public class SettlementService {

    public void processPayment(String invoiceId) {

        // mock payment logic
        boolean success = Math.random() > 0.1;

        if (!success) {
            throw new RuntimeException("payment_failed");
        }

        // mark invoice paid (extend later)
    }

    public void createInvoice(Lot lot) {

        if (lot == null || lot.getCurrentWinnerId() == null) {
            return;
        }

        long hammerPrice = lot.getCurrentBid();

        // 15% buyer premium
        long buyerPremium = Math.round(hammerPrice * 0.15);

        long total = hammerPrice + buyerPremium;

        // Simulate invoice creation (replace with DB later)
        System.out.println("========== INVOICE GENERATED ==========");
        System.out.println("Lot ID: " + lot.getId());
        System.out.println("Winner: " + lot.getCurrentWinnerId());
        System.out.println("Hammer Price: " + hammerPrice);
        System.out.println("Buyer Premium: " + buyerPremium);
        System.out.println("Total Due: " + total);
        System.out.println("Status: PENDING");
        System.out.println("=======================================");
    }

    public void processPendingPayments() {

        System.out.println("==== PROCESSING PAYMENTS ====");

        // simulate multiple invoices
        for (int i = 1; i <= 3; i++) {

            boolean success = Math.random() > 0.1; // 90% success

            if (success) {
                System.out.println("Invoice " + i + " → PAYMENT SUCCESS");
            } else {
                System.out.println("Invoice " + i + " → PAYMENT FAILED (will retry)");
            }
        }

        System.out.println("==== PAYMENT CYCLE COMPLETE ====");
    }
}