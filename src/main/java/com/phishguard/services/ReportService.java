package com.phishguard.services;

import com.phishguard.models.Report;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ReportService {

    boolean submitReport(Report report) throws SQLException;

    List<Report> getUserReports(int userId) throws SQLException;

    List<Report> getAllReports() throws SQLException;

    List<Report> getReportsByStatus(String status) throws SQLException;

    boolean updateReportStatus(int reportId, String status) throws SQLException;
}