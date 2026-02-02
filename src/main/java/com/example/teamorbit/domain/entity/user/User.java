package com.example.teamorbit.domain.entity.user;

import com.example.teamorbit.domain.entity.address.Address;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Table(name = "users")
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id",unique = true, nullable = false,insertable = false,updatable = false)
    UUID id;

    @Column(name = "username",nullable = false, unique = true)
    String username;

    @Column(name = "password",nullable = false)
    String password;

    @Column(name = "fist_name",nullable = false)
    String firstName;

    @Column(name = "last_name",nullable = false)
    String lastName;

    @Column(name = "phone_number", nullable = false,unique = true)
    String phoneNumber;

    @Column(name = "email",nullable = false,unique = true)
    String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role",nullable = false)
    @Builder.Default
    Role role = Role.USER;

    @Builder.Default
    @Column(name = "enabled",nullable = false)
    Boolean enabled = true;

    @Builder.Default
    @Column(name = "account_non_locked",nullable = false)
    Boolean accountNonLocked = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    Address address;
}
