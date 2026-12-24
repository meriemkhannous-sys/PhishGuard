package com.phishguard.services;

import com.phishguard.models.AnalysisResult;

public interface AnalysisService {
    AnalysisResult analyze(String email);
}