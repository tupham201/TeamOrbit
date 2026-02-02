package com.example.teamorbit.domain.entity.address;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "provinces")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Province {

    @Id
    @Column(length = 20, nullable = false)
    String code;

    @Column(nullable = false)
    String name;

    String nameEn;

    @Column(nullable = false)
    String fullName;

    String fullNameEn;

    String codeName;

    @ManyToOne
    @JoinColumn(name = "administrative_unit_id")
    AdministrativeUnit administrativeUnit;
}
