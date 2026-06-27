package com.aimatchmaker.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String userId;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private UserStatus status = UserStatus.UNVERIFIED;

    private boolean isVip = false;

    public enum UserStatus {
        UNVERIFIED, VERIFIED, FROZEN
    }
}