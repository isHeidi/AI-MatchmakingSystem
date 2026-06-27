package com.aimatchmaker.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "match_results")
@Data
public class MatchResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matchId;
    private String userId;
    private String targetUserId;
    private int totalScore;
    private int personalityScore;
    private int valueScore;
    private int interestScore;
}