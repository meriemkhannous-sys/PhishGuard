package com.phishguard.controllers;

import com.phishguard.models.Report;
import com.phishguard.models.User;
import com.phishguard.services.ReportService;
import com.phishguard.services.UserService;
import com.phishguard.services.impl.ReportServiceImpl;
import com.phishguard.services.impl.UserServiceImpl;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.List;

public class AdminController {

    @FXML
    private TableView<Report> reportsTable;

    @FXML
    private TableView<User> usersTable;

    @FXML
    private Label messageLabel;

    private final ReportService reportService = new ReportServiceImpl();
    private final UserService userService = new UserServiceImpl();

    @FXML
    private void initialize() {
        loadReports();
        loadUsers();
    }

    private void loadReports() {
        try {
            List<Report> reports = reportService.getAllReports();
            reportsTable.getItems().setAll(reports);
        } catch (SQLException e) {
            messageLabel.setText("Error loading reports.");
            e.printStackTrace();
        }
    }

    private void loadUsers() {
        try {
            List<User> users = userService.getAllUsers();
            usersTable.getItems().setAll(users);
        } catch (SQLException e) {
            messageLabel.setText("Error loading users.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleMarkAsResolved() {
        Report selectedReport = reportsTable.getSelectionModel().getSelectedItem();

        if (selectedReport == null) {
            messageLabel.setText("Please select a report.");
            return;
        }

        try {
            boolean success = reportService.updateReportStatus(
                    selectedReport.getId(), "RESOLVED"
            );

            if (success) {
                messageLabel.setText("Report marked as resolved.");
                loadReports();
            }
        } catch (SQLException e) {
            messageLabel.setText("Error updating report.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteUser() {
        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        if (selectedUser == null) {
            messageLabel.setText("Please select a user.");
            return;
        }

        try {
            boolean success = userService.deleteUser(selectedUser.getId());

            if (success) {
                messageLabel.setText("User deleted successfully.");
                loadUsers();
            }
        } catch (SQLException e) {
            messageLabel.setText("Error deleting user.");
            e.printStackTrace();
        }
    }
}