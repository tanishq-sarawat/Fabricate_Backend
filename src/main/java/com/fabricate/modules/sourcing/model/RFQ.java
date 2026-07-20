package com.fabricate.modules.sourcing.model;

import com.fabricate.modules.identity.model.Identity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor@NoArgsConstructor
@Data
@Entity
@Table(name = "RFQ")
@Builder
public class RFQ {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Identity Brand;

    private String Title;

    @Column(columnDefinition = "TEXT")
    private String Description;

    private Integer targetQuantity;

    private String productCategory;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private RfqStatus status = RfqStatus.OPEN;

    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
    @Builder.Default
    List<Quote> quote =  new ArrayList<>();
}
