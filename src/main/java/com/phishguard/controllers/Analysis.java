package com.phishguard.controllers;

import com.phishguard.models.Indicator;
import com.phishguard.services.analysis.KeywordAnalyzer;
import com.phishguard.services.analysis.UrlAnalyzer;
import com.phishguard.utils.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class Analysis {

    @FXML
    private TextArea emailTextArea;
    @FXML
    private Label resultLabel;
    @FXML
    private ListView<String> indicatorsListView;
    private UrlAnalyzer urlAnalyzer = new UrlAnalyzer();
    private KeywordAnalyzer keywordAnalyzer = new KeywordAnalyzer();
    public void retour(ActionEvent event) throws Exception {
        SceneManager.switchTo("home");
    }

    public void analyser(ActionEvent event) {
        String texte = emailTextArea.getText();

        if (texte == null || texte.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Veuillez coller un email.");
            alert.show();
            return;
        }

        indicatorsListView.getItems().clear();
        int score = 0;

        for (Indicator i : keywordAnalyzer.analyze(texte)) {
            indicatorsListView.getItems().add(i.getDescription() + " (+" + i.getWeight() + ")");
            score += i.getWeight();
        }

        if (score > 100) score = 100;

        String niveau;
        if (score < 30) niveau = "LOW";
        else if (score < 60) niveau = "MEDIUM";
        else niveau = "HIGH";

        resultLabel.setText("Score : " + score + " | Risque : " + niveau);
    }
}