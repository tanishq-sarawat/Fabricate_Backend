package com.fabricate.modules.identity.controller;

import com.fabricate.modules.identity.dto.AuthRequest;
import com.fabricate.modules.identity.dto.AuthResponse;
import com.fabricate.modules.identity.service.IdentityService;
import com.fabricate.modules.identity.service.IdentityServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private IdentityService identityService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest authRequest) {
        return identityService.register(authRequest);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        return identityService.login(authRequest);
    }
}
