package com.phishguard.services.analysis;

import com.phishguard.models.Indicator;
import java.util.ArrayList;
import java.util.List;

public class KeywordAnalyzer {

    private String[] motsSuspects = {
            "urgent", "mot de passe", "cliquez ici",
            "vérifiez votre compte", "password", "click here"
    };

    public List<Indicator> analyze(String text) {
        List<Indicator> resultat = new ArrayList<>();
        String texte = text.toLowerCase();
        for (String mot : motsSuspects) {
            if (texte.contains(mot)) {
                resultat.add(new Indicator("KEYWORD", mot, 20));
            }
        }
        return resultat;
    }
}