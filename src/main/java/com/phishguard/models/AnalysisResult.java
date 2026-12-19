package com.phishguard.models;

import java.time.LocalDateTime;
import java.util.List;

public class AnalysisResult {
    private int id;
    private String content;
    private int score;
    private RiskLevel level;
    private List<Indicator> indicators;
    private LocalDateTime date;

    public AnalysisResult(String content, int score, RiskLevel level, List<Indicator> indicators) {
        this.content = content;
        this.score = score;
        this.level = level;
        this.indicators = indicators;
        this.date = LocalDateTime.now();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getContent() { return content; }
    public int getScore() { return score; }
    public RiskLevel getLevel() { return level; }
    public List<Indicator> getIndicators() { return indicators; }
    public LocalDateTime getDate() { return date; }
}