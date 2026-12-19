package com.phishguard.models;

public class Indicator {
    private String type;        // "KEYWORD" ou "URL"
    private String description;
    private int weight;

    public Indicator(String type, String description, int weight) {
        this.type = type;
        this.description = description;
        this.weight = weight;
    }

    public String getType() { return type; }
    public String getDescription() { return description; }
    public int getWeight() { return weight; }
}