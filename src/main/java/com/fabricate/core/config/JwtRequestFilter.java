package com.fabricate.core.config;

import com.fabricate.core.util.JwtUtil;
import com.fabricate.modules.identity.model.Identity;
import com.fabricate.modules.identity.model.Role;
import com.fabricate.modules.identity.repository.IdentityRepository;
import com.fabricate.modules.identity.service.IdentityService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private IdentityRepository identityRepository;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authToken = request.getHeader("Authorization");
        String email = null;
        String token = null;
        String role = null;
        if (authToken != null && authToken.startsWith("Bearer ")) {
            token = authToken.substring(7);
            email  = jwtUtil.extractEmail(token);
            role = jwtUtil.extractRole(token);
        }
        if(email != null){
            Optional<Identity> user = identityRepository.findByEmail(email);
            if (user.isPresent() && !jwtUtil.isExpired(token)) {
                String cleanRole = role.trim();
                if (!cleanRole.startsWith("ROLE_")) {
                    cleanRole = "ROLE_" + cleanRole;
                }
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user.get().getEmail(), null, List.of(new SimpleGrantedAuthority(cleanRole)));
                authentication.setDetails(new WebAuthenticationDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }
}
