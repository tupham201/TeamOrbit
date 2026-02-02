package com.example.teamorbit.domain.entity.address;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "administrative_units")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdministrativeUnit {

    @Id
    Integer id;

    String fullName;
    String fullNameEn;
    String shortName;
    String shortNameEn;
    String codeName;
    String codeNameEn;
}
