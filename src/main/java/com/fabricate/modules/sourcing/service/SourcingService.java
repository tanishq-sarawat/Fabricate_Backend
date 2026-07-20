package com.fabricate.modules.sourcing.service;

import com.fabricate.modules.sourcing.model.Quote;
import com.fabricate.modules.sourcing.model.QuoteStatus;
import com.fabricate.modules.sourcing.model.RFQ;
import org.springframework.stereotype.Service;

import java.util.List;
public interface SourcingService {
    RFQ createRFQ(RFQ rfq,String BrandEmail);
    Quote submitQuote(Quote quote,String ManufacturerMail,Long rfqId);
    List<RFQ> getRfqByBrand(String brand);
    List<RFQ> getAllRfq();
    Quote UpdateQuoteStatus(Long quoteId, String status);
}
