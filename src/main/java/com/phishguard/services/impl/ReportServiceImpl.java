package com.phishguard.services.impl;

import com.phishguard.dao.ReportDao;
import com.phishguard.dao.impl.ReportDaoImpl;
import com.phishguard.models.Report;
import com.phishguard.services.ReportService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ReportServiceImpl implements ReportService {

    private final ReportDao reportDao;

    public ReportServiceImpl() {
        this.reportDao = new ReportDaoImpl();
    }

    @Override
    public boolean submitReport(Report report) throws SQLException {
        if (report == null
                || report.getUserId() <= 0
                || report.getAnalysisId() <= 0
                || report.getMessage() == null
                || report.getMessage().isBlank()) {
            return false;
        }

        if (report.getStatus() == null || report.getStatus().isBlank()) {
            report.setStatus("PENDING");
        }

        return reportDao.save(report);
    }

    @Override
    public List<Report> getUserReports(int userId) throws SQLException {
        return reportDao.findByUserId(userId);
    }

    @Override
    public List<Report> getAllReports() throws SQLException {
        return reportDao.findAll();
    }

    @Override
    public List<Report> getReportsByStatus(String status) throws SQLException {
        return reportDao.findByStatus(status);
    }

    @Override
    public boolean updateReportStatus(int reportId, String status) throws SQLException {
        Optional<Report> optionalReport = reportDao.findById(reportId);

        if (optionalReport.isEmpty()) {
            return false;
        }

        if (!status.equals("PENDING")
                && !status.equals("IN_PROGRESS")
                && !status.equals("RESOLVED")) {
            return false;
        }

        Report report = optionalReport.get();
        report.setStatus(status);

        return reportDao.update(report);
    }
}