package com.phishguard.dao.impl;

import com.phishguard.dao.AnalysisDao;
import com.phishguard.models.AnalysisResult;
import com.phishguard.models.Indicator;
import com.phishguard.utils.DBConnection;
import java.sql.*;

public class AnalysisDaoImpl implements AnalysisDao {

    @Override
    public void save(AnalysisResult result) throws SQLException {
        String sqlAnalysis = "INSERT INTO analysis (content, score, risk_level, created_at) VALUES (?, ?, ?, ?)";
        String sqlIndicator = "INSERT INTO indicator (analysis_id, type, description, weight) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            int analysisId;
            try (PreparedStatement ps = con.prepareStatement(sqlAnalysis, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, result.getContent());
                ps.setInt(2, result.getScore());
                ps.setString(3, result.getLevel().name());
                ps.setTimestamp(4, Timestamp.valueOf(result.getDate()));
                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();
                keys.next();
                analysisId = keys.getInt(1);
                result.setId(analysisId);
            }

            try (PreparedStatement ps = con.prepareStatement(sqlIndicator)) {
                for (Indicator i : result.getIndicators()) {
                    ps.setInt(1, analysisId);
                    ps.setString(2, i.getType());
                    ps.setString(3, i.getDescription());
                    ps.setInt(4, i.getWeight());
                    ps.executeUpdate();
                }
            }
        }
    }
}