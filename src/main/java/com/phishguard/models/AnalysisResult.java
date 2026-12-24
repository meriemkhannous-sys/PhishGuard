
package com.phishguard.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AnalysisResult {

    private int id;
    private int userId;
    private String content;
    private int score;
    private RiskLevel level;
    private List<Indicator> indicators;
    private LocalDateTime date;

    // Constructeur vide
    public AnalysisResult() {
        this.indicators = new ArrayList<>();
        this.date = LocalDateTime.now();
    }

    // Constructeur pour l'analyse
    public AnalysisResult(String content, int score, RiskLevel level,
                          List<Indicator> indicators) {
        this.content = content;
        this.score = score;
        this.level = level;
        this.indicators = indicators != null ? indicators : new ArrayList<>();
        this.date = LocalDateTime.now();
    }

    // Constructeur avec utilisateur
    public AnalysisResult(int userId, String content, int score,
                          String riskLevel, List<Indicator> indicators) {
        this.userId = userId;
        this.content = content;
        this.score = score;
        this.level = RiskLevel.valueOf(riskLevel.toUpperCase());
        this.indicators = indicators != null ? indicators : new ArrayList<>();
        this.date = LocalDateTime.now();
    }

    // Constructeur complet
    public AnalysisResult(int id, int userId, String content, int score,
                          String riskLevel, List<Indicator> indicators) {
        this(userId, content, score, riskLevel, indicators);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getEmailContent() { return content; }
    public void setEmailContent(String emailContent) { this.content = emailContent; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public RiskLevel getLevel() { return level; }
    public void setLevel(RiskLevel level) { this.level = level; }

    public String getRiskLevel() {
        return level != null ? level.name() : null;
    }

    public void setRiskLevel(String riskLevel) {
        this.level = riskLevel != null
                ? RiskLevel.valueOf(riskLevel.toUpperCase()) : null;
    }

    public List<Indicator> getIndicators() { return indicators; }

    public void setIndicators(List<Indicator> indicators) {
        this.indicators = indicators != null ? indicators : new ArrayList<>();
    }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
