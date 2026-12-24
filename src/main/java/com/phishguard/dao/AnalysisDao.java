package com.phishguard.dao;

import com.phishguard.models.AnalysisResult;
import java.sql.SQLException;

public interface AnalysisDao {
    void save(AnalysisResult result) throws SQLException;
}