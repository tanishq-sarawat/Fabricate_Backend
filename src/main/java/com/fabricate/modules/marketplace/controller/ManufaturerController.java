package com.fabricate.modules.marketplace.controller;

import com.fabricate.core.config.JwtRequestFilter;
import com.fabricate.modules.marketplace.dto.InquiryDto;
import com.fabricate.modules.marketplace.dto.searchDto;
import com.fabricate.modules.marketplace.model.Inquiry;
import com.fabricate.modules.marketplace.model.Manufacturer;
import com.fabricate.modules.marketplace.repository.ManufacturerRepository;
import com.fabricate.modules.marketplace.service.MarketplaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/Marketplace")
public class ManufaturerController {
    @Autowired
    private ManufacturerRepository manufacturerRepository;
    @Autowired
    private MarketplaceService marketplaceService;

    @PostMapping("/register")
    @PreAuthorize("hasRole('MANUFACTURER')")
    public ResponseEntity<Manufacturer> register(@RequestBody Manufacturer manufacturer, Principal principal) {
        if(manufacturer==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Manufacturer is null");
        }
        else{
            System.out.println(principal.getName());
            marketplaceService.register(manufacturer,principal.getName());
            return new ResponseEntity<>(manufacturer, HttpStatus.OK);
        }
    }
    @GetMapping("/search")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<List<Manufacturer>> search(@RequestBody searchDto search) {
        return marketplaceService.search(search.getLocation(),search.getMaxMoq(),search.getCertifications());
    }
    @GetMapping("/getall")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<List<Manufacturer>> getAll() {
        return ResponseEntity.ok(manufacturerRepository.findAll());
    }

    @PostMapping("/{manufacturerId}/inquiries")
    @PreAuthorize("hasRole('BRAND')")
    public ResponseEntity<Inquiry> createInquiry(@PathVariable Long manufacturerId, @RequestBody InquiryDto inquiryDto) {
        return marketplaceService.addInquiry(manufacturerId, inquiryDto);
    }

    @GetMapping("/inquiries")
    @PreAuthorize("hasRole('MANUFACTURER')")
    public ResponseEntity<List<Inquiry>> getMyInquiries(Principal principal) {
        return marketplaceService.getInquiriesByManufacturerEmail(principal.getName());
    }

}
