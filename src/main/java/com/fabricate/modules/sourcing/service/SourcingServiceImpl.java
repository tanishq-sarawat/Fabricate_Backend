package com.fabricate.modules.sourcing.service;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.identity.repository.IdentityRepository;
import com.fabricate.modules.marketplace.model.Manufacturer;
import com.fabricate.modules.marketplace.repository.ManufacturerRepository;
import com.fabricate.modules.marketplace.service.MarketplaceService;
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
        return quote;
    }
}
