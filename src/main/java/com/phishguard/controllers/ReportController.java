package com.phishguard.controllers;

import com.phishguard.models.Report;
import com.phishguard.services.ReportService;
import com.phishguard.services.impl.ReportServiceImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.sql.SQLException;

public class ReportController {

    @FXML
    private TextArea messageField;

    @FXML
    private Label messageLabel;

    private final ReportService reportService = new ReportServiceImpl();

    private int currentUserId;
    private int currentAnalysisId;

    public void setReportData(int userId, int analysisId) {
        this.currentUserId = userId;
        this.currentAnalysisId = analysisId;
    }

    @FXML
    private void handleSubmitReport() {
        String message = messageField.getText();

        Report report = new Report(
                currentUserId,
                currentAnalysisId,
                message,
                "PENDING"
        );

        try {
            boolean success = reportService.submitReport(report);

            if (success) {
                messageLabel.setText("Report submitted successfully!");
                messageField.clear();
            } else {
                messageLabel.setText("Unable to submit report.");
            }

        } catch (SQLException e) {
            messageLabel.setText("Database error.");
            e.printStackTrace();
        }
    }
}