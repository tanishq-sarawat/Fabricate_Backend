package com.fabricate.modules.sourcing.model;

import com.fabricate.modules.marketplace.model.Manufacturer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Quote")
@Builder
@Data
public class Quote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rfq_id", nullable = false)
    @JsonIgnore
    RFQ rfq;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manufacturer_id", nullable = false)
    private Manufacturer manufacturer;

    @Column(nullable = false)
    private BigDecimal PriceperUnit;

    @Column(columnDefinition = "TEXT")
    private String TermsAndConditions;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    QuoteStatus quoteStatus = QuoteStatus.PENDING;
}
