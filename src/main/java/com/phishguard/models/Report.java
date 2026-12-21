package com.phishguard.models;

public class Report {

    private int id;
    private int userId;
    private int analysisId;
    private String message;
    private String status;

    public Report() {
    }

    public Report(int userId, int analysisId, String message, String status) {
        this.userId = userId;
        this.analysisId = analysisId;
        this.message = message;
        this.status = status;
    }

    public Report(int id, int userId, int analysisId, String message, String status) {
        this(userId, analysisId, message, status);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getAnalysisId() { return analysisId; }
    public void setAnalysisId(int analysisId) { this.analysisId = analysisId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}