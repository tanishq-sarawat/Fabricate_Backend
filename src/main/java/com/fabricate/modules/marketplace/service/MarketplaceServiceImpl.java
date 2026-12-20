package com.fabricate.modules.marketplace.service;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.identity.repository.IdentityRepository;
import com.fabricate.modules.identity.service.IdentityService;
import com.fabricate.modules.identity.service.IdentityServiceImpl;
import com.fabricate.modules.marketplace.dto.InquiryDto;
import com.fabricate.modules.marketplace.model.Inquiry;
import com.fabricate.modules.marketplace.model.Manufacturer;
import com.fabricate.modules.marketplace.repository.ManufacturerRepository;
import com.fabricate.modules.notification.model.NotificationSection;
import com.fabricate.modules.notification.service.NotificationService;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MarketplaceServiceImpl implements MarketplaceService {
    @Autowired
    private ManufacturerRepository manufacturerRepository;
    @Autowired
    private IdentityService identityService;
    @Autowired
    private IdentityRepository identityRepository;
    @Autowired
    private NotificationService notificationService;


    @Override
    @Transactional
    public ResponseEntity<Manufacturer> register(Manufacturer manufacturer,String email) {
        Optional<Identity> identity = identityRepository.findByEmail(email);
        identity.ifPresent(manufacturer::setIdentity);
        System.out.println(manufacturer.getIdentity());
        manufacturerRepository.save(manufacturer);
        identity.ifPresent(id -> {
            try {
                notificationService.createNotification(
                        id,
                        NotificationSection.FACILITY,
                        "Facility Profile Live",
                        "\"" + manufacturer.getFactoryname() + "\" is now registered on the Fabricate network.",
                        "/app/register-facility"
                );
            } catch (Exception ignored) {
            }
        });
        return new ResponseEntity<>(manufacturer, HttpStatus.OK);

    }

    @Override
    public ResponseEntity<List<Manufacturer>> search(String location,Integer maxMoq,String certification) {
        List<Manufacturer> manufacturers = manufacturerRepository.searchMarketplace(location,maxMoq,certification);
        return new ResponseEntity<>(manufacturers, HttpStatus.OK);
    }

    @Override
    public Manufacturer getbyEmail(String email) {
        Optional<Identity> identity = identityRepository.findByEmail(email);
        if (identity.isPresent()) {
           return manufacturerRepository.findAll().stream()
                   .filter(m -> m.getIdentity().getEmail().equals(email))
                   .findFirst()
                   .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Identity not found"));
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Identity not found");
    }

    @Override
    @Transactional
    public ResponseEntity<Inquiry> addInquiry(Long manufacturerId, InquiryDto inquiryDto) {
        if (inquiryDto == null || inquiryDto.getSubject() == null || inquiryDto.getSubject().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Inquiry subject is required");
        }
        String subject = inquiryDto.getSubject().trim();
        if (subject.length() > 250) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Inquiry subject must not exceed 250 characters");
        }

        Manufacturer manufacturer = manufacturerRepository.findById(manufacturerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Manufacturer not found"));

        Inquiry inquiry = Inquiry.builder()
                .subject(subject)
                .message(inquiryDto.getMessage())
                .build();

        manufacturer.addInquiry(inquiry);
        manufacturerRepository.save(manufacturer);

        if (manufacturer.getIdentity() != null) {
            try {
                notificationService.createNotification(
                        manufacturer.getIdentity(),
                        NotificationSection.INQUIRIES,
                        "New Brand Inquiry",
                        subject,
                        "/app/inquiries"
                );
            } catch (Exception ignored) {
            }
        }

        return new ResponseEntity<>(inquiry, HttpStatus.CREATED);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<List<Inquiry>> getInquiriesByManufacturerEmail(String email) {
        Manufacturer manufacturer = getbyEmail(email);
        return ResponseEntity.ok(manufacturer.getInquiries());
    }
}
