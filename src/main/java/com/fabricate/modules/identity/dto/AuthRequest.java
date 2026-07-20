package com.fabricate.modules.identity.dto;

import com.fabricate.modules.identity.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {
    @NonNull
    private String email;
    @NonNull
    private String password;
    private Role role;
}
