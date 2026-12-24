
package com.phishguard.utils;

import com.phishguard.controllers.ReportController;
import com.phishguard.dao.impl.UserDaoImpl;
import com.phishguard.models.User;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

/**
 * Navigation between screens.
 *
 * The static part loads the screens. The @FXML part is the controller of the
 * two navigation fragments, sidebar.fxml and home_menu.fxml.
 */
public class SceneManager {

    private static final String LOGIN = "login";
    private static final String HOME = "home";
    private static final String ANALYSIS = "analysis";
    private static final String REPORTS = "my_reports";
    private static final String ADMIN = "admin";

    /** Text that LoginController displays when the credentials are accepted. */
    private static final String LOGIN_SUCCESS = "Login successful!";

    private static Stage stage;
    private static User currentUser;
    private static String currentView;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void switchTo(String fxmlFile) {
        if (!isAllowed(fxmlFile)) {
            return;
        }

        String previousView = currentView;
        currentView = fxmlFile;

        try {
            FXMLLoader loader = new FXMLLoader(
                    SceneManager.class.getResource("/views/" + fxmlFile + ".fxml")
            );
            Parent root = loader.load();

            if (LOGIN.equals(fxmlFile)) {
                openHomeAfterLogin(loader.getNamespace());
            } else if (loader.getController() instanceof ReportController controller) {
                connectReportData(root, controller);
            }

            show(root, LOGIN.equals(fxmlFile) || LOGIN.equals(previousView));

        } catch (IOException e) {
            currentView = previousView;
            e.printStackTrace();
        }
    }

    /** Only the login screen is public, and admin screens need the ADMIN role. */
    private static boolean isAllowed(String view) {
        if (LOGIN.equals(view)) {
            return true;
        }
        return currentUser != null && (!view.startsWith(ADMIN) || isAdmin());
    }

    private static boolean isAdmin() {
        return currentUser != null && "ADMIN".equalsIgnoreCase(currentUser.getRole());
    }

    private static void show(Parent root, boolean resizeWindow) {
        if (stage.getScene() == null || resizeWindow) {
            boolean firstDisplay = stage.getScene() == null;
            stage.setScene(new Scene(root));
            if (!firstDisplay && !stage.isMaximized()) {
                stage.sizeToScene();
                stage.centerOnScreen();
            }
        } else {
            // Keeps the window size chosen by the user.
            stage.getScene().setRoot(root);
        }
        stage.show();

        if (!LOGIN.equals(currentView)) {
            // Otherwise the first navigation button always looks selected.
            root.requestFocus();
        }
    }

    /**
     * LoginController reports a successful login only through its message label,
     * so that message is what triggers the move to the home screen.
     */
    private static void openHomeAfterLogin(Map<String, Object> loginFields) {
        TextField emailField = (TextField) loginFields.get("emailField");
        Label messageLabel = (Label) loginFields.get("messageLabel");

        messageLabel.textProperty().addListener((observable, oldText, newText) -> {
            if (!LOGIN_SUCCESS.equals(newText)) {
                return;
            }
            String email = emailField.getText();
            Platform.runLater(() -> {
                try {
                    currentUser = new UserDaoImpl().findByEmail(email).orElse(null);
                    switchTo(HOME);
                } catch (SQLException e) {
                    messageLabel.setText("Database error.");
                    e.printStackTrace();
                }
            });
        });
    }

    /** Gives ReportController the logged-in user and the analysis number typed on screen. */
    private static void connectReportData(Parent root, ReportController controller) {
        int userId = currentUser.getId();
        controller.setReportData(userId, 0);

        TextField numberField = (TextField) root.lookup("#analysisNumberField");
        numberField.setTextFormatter(new TextFormatter<>(change ->
                change.getControlNewText().matches("\\d{0,9}") ? change : null));
        numberField.textProperty().addListener((observable, oldText, newText) ->
                controller.setReportData(userId, newText.isEmpty() ? 0 : Integer.parseInt(newText)));
    }

    // ---------- Controller of sidebar.fxml and home_menu.fxml ----------

    @FXML
    private Label userLabel;

    @FXML
    private Button homeButton;

    @FXML
    private Button analysisButton;

    @FXML
    private Button reportsButton;

    @FXML
    private Button adminButton;

    @FXML
    private Region adminCard;

    @FXML
    private void initialize() {
        if (userLabel != null && currentUser != null) {
            userLabel.setText(currentUser.getUsername());
        }
        showOnlyToAdmin(adminButton);
        showOnlyToAdmin(adminCard);

        markActive(homeButton, HOME);
        markActive(analysisButton, ANALYSIS);
        markActive(reportsButton, REPORTS);
        markActive(adminButton, ADMIN);
    }

    private static void showOnlyToAdmin(Region node) {
        if (node != null) {
            node.setVisible(isAdmin());
            node.setManaged(isAdmin());
        }
    }

    private static void markActive(Button button, String view) {
        if (button != null && view.equals(currentView)) {
            button.getStyleClass().add("nav-button-active");
        }
    }

    @FXML
    private void openHome() {
        switchTo(HOME);
    }

    @FXML
    private void openAnalysis() {
        switchTo(ANALYSIS);
    }

    @FXML
    private void openReports() {
        switchTo(REPORTS);
    }

    @FXML
    private void openAdmin() {
        switchTo(ADMIN);
    }

    @FXML
    private void logout() {
        currentUser = null;
        switchTo(LOGIN);
    }
}
