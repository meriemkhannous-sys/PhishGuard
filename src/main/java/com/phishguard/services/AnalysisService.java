package com.phishguard.services.impl;

import com.phishguard.dao.AnalysisDao;
import com.phishguard.dao.impl.AnalysisDaoImpl;
import com.phishguard.models.AnalysisResult;
import com.phishguard.models.Indicator;
import com.phishguard.models.RiskLevel;
import com.phishguard.services.AnalysisService;
import com.phishguard.services.analysis.KeywordAnalyzer;
import com.phishguard.services.analysis.UrlAnalyzer;
import java.util.ArrayList;
import java.util.List;

public class AnalysisServiceImpl implements AnalysisService {

    private KeywordAnalyzer keywordAnalyzer = new KeywordAnalyzer();
    private UrlAnalyzer urlAnalyzer = new UrlAnalyzer();
    private AnalysisDao analysisDao = new AnalysisDaoImpl();

    @Override
    public AnalysisResult analyze(String email) {
        List<Indicator> indicators = new ArrayList<>();
        indicators.addAll(keywordAnalyzer.analyze(email));
        indicators.addAll(urlAnalyzer.analyze(email));

        int score = 0;
        for (Indicator i : indicators) {
            score += i.getWeight();
        }
        if (score > 100) score = 100;

        RiskLevel level;
        if (score < 30) level = RiskLevel.LOW;
        else if (score < 60) level = RiskLevel.MEDIUM;
        else level = RiskLevel.HIGH;

        AnalysisResult result = new AnalysisResult(email, score, level, indicators);

        try {
            analysisDao.save(result);
        } catch (Exception e) {
            System.out.println("Erreur d'enregistrement : " + e.getMessage());
        }
        return result;    }
}