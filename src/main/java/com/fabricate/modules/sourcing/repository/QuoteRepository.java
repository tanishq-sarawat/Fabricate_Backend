package com.fabricate.modules.sourcing.repository;

import com.fabricate.modules.sourcing.model.Quote;
import com.fabricate.modules.sourcing.model.RFQ;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuoteRepository extends JpaRepository<Quote,Long> {
    List<Quote> findByManufacturer_Id(Integer manufacturer_id);
}
