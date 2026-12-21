package com.phishguard.dao;

import com.phishguard.models.Report;

import java.sql.SQLException;
import java.util.List;

public interface ReportDao extends IDao<Report> {

    List<Report> findByUserId(int userId) throws SQLException;

    List<Report> findByStatus(String status) throws SQLException;
}