package com.phishguard.services.analysis;

import com.phishguard.models.Indicator;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UrlAnalyzer {

    private String[] raccourcis = {"bit.ly", "tinyurl.com", "goo.gl", "t.co", "ow.ly"};

    public List<Indicator> analyze(String text) {
        List<Indicator> resultat = new ArrayList<>();

        // Trouver tous les liens du texte
        Matcher m = Pattern.compile("https?://\\S+").matcher(text.toLowerCase());

        while (m.find()) {
            String url = m.group();

            // Extraire le nom de domaine : après "://" et avant le premier "/"
            String hote = url.replaceFirst("https?://", "").split("[/?#]")[0];

            // 1. Pas de HTTPS
            if (url.startsWith("http://")) {
                resultat.add(new Indicator("URL", "Lien sans HTTPS : " + url, 10));
            }

            // 2. Caractère @ dans le lien
            if (hote.contains("@")) {
                resultat.add(new Indicator("URL", "Lien avec @ (domaine caché) : " + url, 25));
                hote = hote.substring(hote.lastIndexOf('@') + 1);
            }

            // 3. Adresse IP à la place du domaine
            if (hote.matches("\\d{1,3}(\\.\\d{1,3}){3}(:\\d+)?")) {
                resultat.add(new Indicator("URL", "Adresse IP à la place du domaine : " + hote, 30));
            }

            // 4. Lien raccourci
            for (String r : raccourcis) {
                if (hote.equals(r)) {
                    resultat.add(new Indicator("URL", "Lien raccourci : " + hote, 20));
                }
            }
        }
        return resultat;
    }
}