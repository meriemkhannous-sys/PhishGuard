module com.phishguard {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.zaxxer.hikari;

    exports com.phishguard;

    opens com.phishguard.controllers to javafx.fxml;
    opens com.phishguard to javafx.fxml;
}