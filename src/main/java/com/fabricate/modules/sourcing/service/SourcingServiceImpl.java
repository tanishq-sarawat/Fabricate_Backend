package com.fabricate.modules.sourcing.service;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.identity.repository.IdentityRepository;
import com.fabricate.modules.marketplace.model.Manufacturer;
import com.fabricate.modules.marketplace.repository.ManufacturerRepository;
import com.fabricate.modules.marketplace.service.MarketplaceService;
import com.fabricate.modules.notification.model.NotificationSection;
import com.fabricate.modules.notification.service.NotificationService;
import com.fabricate.modules.sourcing.model.Quote;
import com.fabricate.modules.sourcing.model.QuoteStatus;
import com.fabricate.modules.sourcing.model.RFQ;
import com.fabricate.modules.sourcing.repository.QuoteRepository;
import com.fabricate.modules.sourcing.repository.RfqRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SourcingServiceImpl implements SourcingService {

    @Autowired
    private RfqRepository rfqRepository;
    @Autowired
    private QuoteRepository quoteRepository;
    @Autowired
   private IdentityRepository identityRepository;
    @Autowired
    private MarketplaceService marketplaceService;
    @Autowired
    private ManufacturerRepository manufacturerRepository;
    @Autowired
    private NotificationService notificationService;


    @Override
    public RFQ createRFQ(RFQ rfq,String BrandEmail) {
        if(rfq == null || BrandEmail == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }
        else{
            Optional<Identity> Brand  =identityRepository.findByEmail(BrandEmail);
            if(Brand.isPresent()) {
                rfq.setBrand(Brand.get());
                rfqRepository.save(rfq);
                notifyManufacturersOfNewRfq(rfq, Brand.get().getId());
                return rfq;
            }
            else {
                throw new IllegalArgumentException("Brand not found");
            }
        }
    }
    @Override
    public Quote submitQuote(Quote quote,String ManufacturerMail,Long rfqId) {
        Optional<RFQ> find = rfqRepository.findById(rfqId);
        Manufacturer current = marketplaceService.getbyEmail(ManufacturerMail);
        if(find.isPresent()) {
            quote.setManufacturer(current);
            quote.setRfq(find.get());
            quote.setQuoteStatus(QuoteStatus.PENDING);
            quoteRepository.save(quote);
            notifySafely(() -> notificationService.createNotification(
                    find.get().getBrand(),
                    NotificationSection.SOURCING,
                    "New Quote Received",
                    "Quote of $" + quote.getPriceperUnit() + "/unit submitted for \"" + find.get().getTitle() + "\"",
                    "/app/sourcing"
            ));
            return quote;
        }
        else {
            throw new IllegalArgumentException("Quote not found");
        }
    }

    @Override
    public List<RFQ> getRfqByBrand(String brandMail) {
        Optional<Identity> user = identityRepository.findByEmail(brandMail);
        if(user.isPresent()) {
            return rfqRepository.findByBrand(user.get());
        }
        else {
            throw new IllegalArgumentException("Brand not found");
        }

    }

    @Override
    public List<RFQ> getAllRfq() {
        List<RFQ> rfqs = rfqRepository.findAll();
        return rfqs;
    }

    @Override
    public Quote UpdateQuoteStatus(Long quoteId,String status) {
        Quote quote = quoteRepository.findById(quoteId).get();
        if(status.equals("ACCEPTED")) {
            quote.setQuoteStatus(QuoteStatus.ACCEPTED);
        }
        else if(status.equals("DECLINED")) {
            quote.setQuoteStatus(QuoteStatus.DECLINED);
        }
        quoteRepository.save(quote);
        if (quote.getManufacturer() != null && quote.getManufacturer().getIdentity() != null) {
            String rfqTitle = quote.getRfq() != null ? quote.getRfq().getTitle() : "an RFQ";
            notifySafely(() -> notificationService.createNotification(
                    quote.getManufacturer().getIdentity(),
                    NotificationSection.SOURCING,
                    "Quote " + status,
                    "Your quote for \"" + rfqTitle + "\" was " + status.toLowerCase(),
                    "/app/sourcing"
            ));
        }
        return quote;
    }

    private void notifyManufacturersOfNewRfq(RFQ rfq, Integer brandIdentityId) {
        manufacturerRepository.findAll().stream()
                .map(Manufacturer::getIdentity)
                .filter(id -> id != null && !id.getId().equals(brandIdentityId))
                .distinct()
                .forEach(recipient -> notifySafely(() -> notificationService.createNotification(
                        recipient,
                        NotificationSection.SOURCING,
                        "New Open RFQ",
                        "\"" + rfq.getTitle() + "\" (" + rfq.getTargetQuantity() + " units) is open for quotes",
                        "/app/sourcing"
                )));
    }

    private void notifySafely(Runnable action) {
        try {
            action.run();
        } catch (Exception ignored) {
            // Keep core sourcing flow resilient if notification dispatch fails
        }
    }
}
