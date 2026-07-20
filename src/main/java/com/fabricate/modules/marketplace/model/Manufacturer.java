package com.fabricate.modules.marketplace.model;

import com.fabricate.modules.identity.model.Identity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "Manufacturer")
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
@Builder
public class Manufacturer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    String factoryname;

    @ManyToOne
    @JoinColumn(name = "identity_id")
    Identity identity;

    String location;

    Integer moq;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "capabilities_data",columnDefinition = "jsonb")
    Map<String,Object> capabilitiesData;
}
