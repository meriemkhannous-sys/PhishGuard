module com.phishguard {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.phishguard to javafx.fxml;
    opens com.phishguard.controllers to javafx.fxml;
    exports com.phishguard;
}