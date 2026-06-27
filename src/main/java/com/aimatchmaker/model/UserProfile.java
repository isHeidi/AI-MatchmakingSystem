package com.aimatchmaker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "user_profiles")
@Data
public class UserProfile {
    @Id
    private String userId;
    private String nickname;
    private String gender;
    private String birthDate;
    private int height;
    private String education;
    private String city;
    private String interests;
    private float completeness;
}