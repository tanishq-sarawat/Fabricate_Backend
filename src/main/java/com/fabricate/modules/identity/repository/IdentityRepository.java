package com.fabricate.modules.identity.repository;
import com.fabricate.modules.identity.model.Identity;

import com.fabricate.modules.sourcing.model.RFQ;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface IdentityRepository extends JpaRepository<Identity, Integer> {
    boolean existsByEmail(String email);
    Optional<Identity> findByEmail(String email);
}
