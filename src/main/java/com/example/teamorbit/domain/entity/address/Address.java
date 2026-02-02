package com.example.teamorbit.domain.entity.address;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(insertable = false, updatable = false, nullable = false)
    UUID id;

    @ManyToOne
    @JoinColumn(name = "province_code")
    Province province;

    @ManyToOne
    @JoinColumn(name = "ward_code")
    Ward ward;

}
