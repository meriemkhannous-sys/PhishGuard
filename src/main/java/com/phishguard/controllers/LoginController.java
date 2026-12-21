package com.phishguard.controllers;

import com.phishguard.models.User;
import com.phishguard.services.UserService;
import com.phishguard.services.impl.UserServiceImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private final UserService userService = new UserServiceImpl();

    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        try {
            var user = userService.login(email, password);

            if (user.isPresent()) {
                messageLabel.setText("Login successful!");
            } else {
                messageLabel.setText("Invalid email or password.");
            }

        } catch (SQLException e) {
            messageLabel.setText("Database error.");
            e.printStackTrace();
        }
    }
}
