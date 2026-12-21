package com.phishguard.dao.impl;

import com.phishguard.dao.ReportDao;
import com.phishguard.models.Report;
import com.phishguard.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReportDaoImpl implements ReportDao {

    @Override
    public boolean save(Report report) throws SQLException {
        String sql = "INSERT INTO reports (user_id, analysis_id, message, status) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, report.getUserId());
            statement.setInt(2, report.getAnalysisId());
            statement.setString(3, report.getMessage());
            statement.setString(4, report.getStatus());

            if (statement.executeUpdate() > 0) {
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (keys.next()) {
                        report.setId(keys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    @Override
    public Optional<Report> findById(int id) throws SQLException {
        String sql = "SELECT * FROM reports WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapReport(result));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Report> findAll() throws SQLException {
        List<Report> reports = new ArrayList<>();
        String sql = "SELECT * FROM reports";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                reports.add(mapReport(result));
            }
        }
        return reports;
    }

    @Override
    public boolean update(Report report) throws SQLException {
        String sql = "UPDATE reports SET user_id = ?, analysis_id = ?, message = ?, status = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, report.getUserId());
            statement.setInt(2, report.getAnalysisId());
            statement.setString(3, report.getMessage());
            statement.setString(4, report.getStatus());
            statement.setInt(5, report.getId());

            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM reports WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    @Override
    public List<Report> findByUserId(int userId) throws SQLException {
        return findByColumn("user_id", userId);
    }

    @Override
    public List<Report> findByStatus(String status) throws SQLException {
        List<Report> reports = new ArrayList<>();
        String sql = "SELECT * FROM reports WHERE status = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    reports.add(mapReport(result));
                }
            }
        }
        return reports;
    }

    private List<Report> findByColumn(String column, int value) throws SQLException {
        List<Report> reports = new ArrayList<>();
        String sql = "SELECT * FROM reports WHERE " + column + " = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, value);

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    reports.add(mapReport(result));
                }
            }
        }
        return reports;
    }

    private Report mapReport(ResultSet result) throws SQLException {
        return new Report(
                result.getInt("id"),
                result.getInt("user_id"),
                result.getInt("analysis_id"),
                result.getString("message"),
                result.getString("status")
        );
    }
}