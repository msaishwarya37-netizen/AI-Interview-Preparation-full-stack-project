package com.aiportal.repository;

import com.aiportal.model.Report;
import com.aiportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByUserOrderByGeneratedAtDesc(User user);
    Optional<Report> findTopByUserAndReportTypeOrderByGeneratedAtDesc(User user, String reportType);
}
