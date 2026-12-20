package com.fabricate.modules.marketplace.service;

import com.fabricate.modules.marketplace.dto.InquiryDto;
import com.fabricate.modules.marketplace.model.Inquiry;
import com.fabricate.modules.marketplace.model.Manufacturer;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface MarketplaceService {
     ResponseEntity<Manufacturer> register(Manufacturer manufacturer,String email);
     ResponseEntity<List<Manufacturer>> search(String location,Integer maxMoq,String certification);
     Manufacturer getbyEmail(String email);
     ResponseEntity<Inquiry> addInquiry(Long manufacturerId, InquiryDto inquiryDto);
     ResponseEntity<List<Inquiry>> getInquiriesByManufacturerEmail(String email);
}
