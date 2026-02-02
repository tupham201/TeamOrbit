package com.example.teamorbit.domain.entity.address;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "wards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Ward {

    @Id
    @Column(length = 20)
    String code;

    String name;
    String nameEn;
    String fullName;
    String fullNameEn;
    String codeName;

    @ManyToOne
    @JoinColumn(name = "province_code")
    Province province;

    @ManyToOne
    @JoinColumn(name = "administrative_unit_id")
    AdministrativeUnit administrativeUnit;
}
