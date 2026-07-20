package com.fabricate.modules.marketplace.repository;

import com.fabricate.modules.marketplace.model.Manufacturer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ManufacturerRepository extends JpaRepository<Manufacturer, Long> {
    @Query(value = "SELECT m.* FROM Manufacturer m WHERE " +
            "(:location IS NULL OR m.location ILIKE CONCAT('%', :location, '%')) AND " +
            "(:maxMoq IS NULL OR m.moq <= :maxMoq) AND " +
            "(:certification IS NULL OR m.capabilities_data->'certifications' @> jsonb_build_array(:certification))",
            nativeQuery = true)
    List<Manufacturer> searchMarketplace(
            @Param("location") String location,
            @Param("maxMoq") Integer maxMoq,
            @Param("certification") String certification
    );
}
