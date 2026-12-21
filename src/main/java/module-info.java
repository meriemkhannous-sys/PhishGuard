module com.phishguard {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.zaxxer.hikari;

    opens com.phishguard.controllers to javafx.fxml;
}