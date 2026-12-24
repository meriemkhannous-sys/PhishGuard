
package com.phishguard;

import com.phishguard.utils.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class PhishGuardApplication extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);
        stage.setTitle("PhishGuard");
        SceneManager.switchTo("login");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
