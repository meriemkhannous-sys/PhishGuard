
package com.phishguard.models;

public class Indicator {

    private int id;
    private int analysisId;
    private String type;
    private String description;
    private int weight;

    // Constructeur vide
    public Indicator() {
    }

    // Constructeur utilisé par l'analyse
    public Indicator(String type, String description, int weight) {
        this.type = type;
        this.description = description;
        this.weight = weight;
    }

    // Constructeur sans ID
    public Indicator(int analysisId, String type, String description) {
        this.analysisId = analysisId;
        this.type = type;
        this.description = description;
    }

    // Constructeur complet
    public Indicator(int id, int analysisId, String type, String description) {
        this.id = id;
        this.analysisId = analysisId;
        this.type = type;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAnalysisId() { return analysisId; }
    public void setAnalysisId(int analysisId) { this.analysisId = analysisId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
}
