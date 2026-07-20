package com.fabricate.modules.identity.service;

import com.fabricate.core.util.JwtUtil;
import com.fabricate.modules.identity.dto.AuthRequest;
import com.fabricate.modules.identity.dto.AuthResponse;
import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.identity.model.Role;
import com.fabricate.modules.identity.repository.IdentityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class IdentityServiceImpl implements IdentityService {
    private final BCryptPasswordEncoder bCryptPasswordEncoder =  new BCryptPasswordEncoder();
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private IdentityRepository identityRepository;


    @Override
    @Transactional
    public ResponseEntity<?> register(AuthRequest authRequest) {
        if(identityRepository.existsByEmail(authRequest.getEmail())){
            return ResponseEntity.badRequest().body("Email already exists");
        }
       Role assignedRole = authRequest.getRole() != null ? authRequest.getRole():Role.BRAND;

        Identity user = Identity.builder()
                .email(authRequest.getEmail())
                .password(bCryptPasswordEncoder.encode(authRequest.getPassword()))
                .role(assignedRole)
                .build();
        identityRepository.save(user);
        if(Role.BRAND.equals(assignedRole)){
            return ResponseEntity.ok("Create Brand Dashboard");
        }
        if(Role.MANUFACTURER.equals(assignedRole)){
            return ResponseEntity.ok("Create Manufacturer Dashboard");
        }
        return ResponseEntity.ok("Created User Dashboard");

    }
    @Override
    public ResponseEntity<AuthResponse> login(AuthRequest authRequest) {
        Optional<Identity> identity = identityRepository.findByEmail(authRequest.getEmail());
        if(identity.isEmpty() || !bCryptPasswordEncoder.matches(authRequest.getPassword(),identity.get().getPassword())){
            throw new RuntimeException("Invalid email or password");
        }
        String token = jwtUtil.generateToken(identity.get().getEmail(),identity.get().getRole());
        AuthResponse authResponse =AuthResponse.builder()
                .token(token)
                .email(authRequest.getEmail())
                .role(identity.get().getRole())
                .build();
        return ResponseEntity.ok(authResponse);
    }

    @Override
    public ResponseEntity<?> findByEmail(String email) {
        if(!identityRepository.existsByEmail(email)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(identityRepository.findByEmail(email));
    }
}
