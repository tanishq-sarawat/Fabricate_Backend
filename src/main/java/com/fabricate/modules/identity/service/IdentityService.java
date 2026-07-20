package com.fabricate.modules.identity.service;

import com.fabricate.modules.identity.dto.AuthRequest;
import com.fabricate.modules.identity.dto.AuthResponse;
import com.fabricate.modules.identity.model.Identity;
import org.springframework.http.ResponseEntity;

public interface IdentityService {
    ResponseEntity<?> register(AuthRequest authRequest);
    ResponseEntity<AuthResponse> login(AuthRequest authRequest);
    ResponseEntity<?> findByEmail(String email);
}
