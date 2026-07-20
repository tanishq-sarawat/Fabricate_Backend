package com.fabricate.modules.sourcing.controller;

import com.fabricate.core.config.JwtRequestFilter;
import com.fabricate.core.util.JwtUtil;
import com.fabricate.modules.identity.repository.IdentityRepository;
import com.fabricate.modules.marketplace.repository.ManufacturerRepository;
import com.fabricate.modules.marketplace.service.MarketplaceService;
import com.fabricate.modules.sourcing.model.Quote;
import com.fabricate.modules.sourcing.model.QuoteStatus;
import com.fabricate.modules.sourcing.model.RFQ;
import com.fabricate.modules.sourcing.repository.QuoteRepository;
import com.fabricate.modules.sourcing.service.SourcingService;
import com.fabricate.modules.sourcing.service.SourcingServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/Sourcing")
public class SourcingController {


    private final SourcingService sourcingService;
    private final IdentityRepository identityRepository;
    public QuoteRepository quoteRepository;
    public MarketplaceService marketplaceService;

    public SourcingController(SourcingService sourcingService, MarketplaceService marketplaceService, QuoteRepository quoteRepository, IdentityRepository identityRepository) {
        this.sourcingService = sourcingService;
        this.marketplaceService = marketplaceService;
        this.quoteRepository = quoteRepository;
        this.identityRepository = identityRepository;
    }


    @PostMapping("/create/Rfq")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<RFQ> createRfq(@RequestBody RFQ rfq, Principal principal) {
        System.out.println(principal.getName());
        return ResponseEntity.ok(sourcingService.createRFQ(rfq, principal.getName()));
    }

    @PostMapping("/quote/{rfqId}")
    @PreAuthorize("hasRole('MANUFACTURER')")
    public ResponseEntity<Quote> submitQuote(@RequestBody Quote quote, Principal principal,@PathVariable Long rfqId) {
        return ResponseEntity.ok(sourcingService.submitQuote(quote, principal.getName(), rfqId));
    }

    @GetMapping("/allRfq")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<List<RFQ>> getRfq(Principal principal) {
        return ResponseEntity.ok(sourcingService.getRfqByBrand(principal.getName()));
    }

    @GetMapping("/get_all")
    @PreAuthorize("hasRole('MANUFACTURER')")
    public ResponseEntity<List<RFQ>> getAllRfq() {
        return ResponseEntity.ok().body(sourcingService.getAllRfq());
    }

    @PutMapping("/status/{quoteId}")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<Quote> updateQuoteStatus(@PathVariable Long quoteId,@RequestParam("status") String status) {
       return ResponseEntity.ok(sourcingService.UpdateQuoteStatus(quoteId,status));
    }
    @GetMapping("/getallQuoteOnRFQ")
    @PreAuthorize("hasRole('MANUFACTURER')")
    public ResponseEntity<List<Quote>> getAllQuote(Principal principal) {
        return ResponseEntity.ok(quoteRepository.findByManufacturer_Id(marketplaceService.getbyEmail(principal.getName()).getId()));
    }

   

}
