package com.fabricate.modules.sourcing.repository;

import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.sourcing.model.RFQ;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.security.Principal;
import java.util.List;

public interface RfqRepository extends JpaRepository<RFQ,Long> {
    List<RFQ> findByProductCategory(String productcategory);
    @Query("SELECT r FROM RFQ r WHERE r.Brand = :Brand")
    List<RFQ> findByBrand(@Param("Brand") Identity Brand);
}

