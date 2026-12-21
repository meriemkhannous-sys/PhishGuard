
package com.phishguard.models;

import java.util.ArrayList;
import java.util.List;

public class AnalysisResult {

    private int id;
    private int userId;
    private String emailContent;
    private int score;
    private String riskLevel;
    private List<Indicator> indicators;

    // Constructeur vide
    public AnalysisResult() {
        this.indicators = new ArrayList<>();
    }

    // Constructeur sans ID
    public AnalysisResult(int userId, String emailContent,
                          int score, String riskLevel,
                          List<Indicator> indicators) {
        this.userId = userId;
        this.emailContent = emailContent;
        this.score = score;
        this.riskLevel = riskLevel;
        this.indicators = indicators != null
                ? indicators : new ArrayList<>();
    }

    // Constructeur complet
    public AnalysisResult(int id, int userId, String emailContent,
                          int score, String riskLevel,
                          List<Indicator> indicators) {
        this(userId, emailContent, score, riskLevel, indicators);
        this.id = id;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getEmailContent() {
        return emailContent;
    }

    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public List<Indicator> getIndicators() {
        return indicators;
    }

    public void setIndicators(List<Indicator> indicators) {
        this.indicators = indicators != null
                ? indicators : new ArrayList<>();
    }
}
