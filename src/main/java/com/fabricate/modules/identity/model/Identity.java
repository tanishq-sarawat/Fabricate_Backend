package com.fabricate.modules.identity.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "identity")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Identity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Integer id;
    @NonNull
    @Column(unique = true)
    String email;
    @NonNull
    @JsonIgnore
    String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}
