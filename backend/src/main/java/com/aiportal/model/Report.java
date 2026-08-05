package com.aiportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "report_type", nullable = false, length = 30)
    private String reportType;

    @Column(name = "total_interviews_taken")
    private Integer totalInterviewsTaken = 0;

    @Column(name = "avg_score")
    private Double avgScore = 0.0;

    @Column(name = "technical_readiness_percentage")
    private Double technicalReadinessPercentage = 0.0;

    @Column(name = "behavioral_readiness_percentage")
    private Double behavioralReadinessPercentage = 0.0;

    @Column(name = "top_skills", columnDefinition = "TEXT")
    private String topSkills;

    @Column(name = "area_of_improvement", columnDefinition = "TEXT")
    private String areaOfImprovement;

    @Column(name = "report_data_json", columnDefinition = "TEXT")
    private String reportDataJson;

    @Column(name = "generated_at", updatable = false)
    private LocalDateTime generatedAt = LocalDateTime.now();

    public Report() {}

    public Report(Long id, User user, String reportType, Integer totalInterviewsTaken, Double avgScore, Double technicalReadinessPercentage, Double behavioralReadinessPercentage, String topSkills, String areaOfImprovement, String reportDataJson, LocalDateTime generatedAt) {
        this.id = id;
        this.user = user;
        this.reportType = reportType;
        this.totalInterviewsTaken = totalInterviewsTaken != null ? totalInterviewsTaken : 0;
        this.avgScore = avgScore != null ? avgScore : 0.0;
        this.technicalReadinessPercentage = technicalReadinessPercentage != null ? technicalReadinessPercentage : 0.0;
        this.behavioralReadinessPercentage = behavioralReadinessPercentage != null ? behavioralReadinessPercentage : 0.0;
        this.topSkills = topSkills;
        this.areaOfImprovement = areaOfImprovement;
        this.reportDataJson = reportDataJson;
        this.generatedAt = generatedAt != null ? generatedAt : LocalDateTime.now();
    }

    public static ReportBuilder builder() { return new ReportBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
    public Integer getTotalInterviewsTaken() { return totalInterviewsTaken; }
    public void setTotalInterviewsTaken(Integer totalInterviewsTaken) { this.totalInterviewsTaken = totalInterviewsTaken; }
    public Double getAvgScore() { return avgScore; }
    public void setAvgScore(Double avgScore) { this.avgScore = avgScore; }
    public Double getTechnicalReadinessPercentage() { return technicalReadinessPercentage; }
    public void setTechnicalReadinessPercentage(Double technicalReadinessPercentage) { this.technicalReadinessPercentage = technicalReadinessPercentage; }
    public Double getBehavioralReadinessPercentage() { return behavioralReadinessPercentage; }
    public void setBehavioralReadinessPercentage(Double behavioralReadinessPercentage) { this.behavioralReadinessPercentage = behavioralReadinessPercentage; }
    public String getTopSkills() { return topSkills; }
    public void setTopSkills(String topSkills) { this.topSkills = topSkills; }
    public String getAreaOfImprovement() { return areaOfImprovement; }
    public void setAreaOfImprovement(String areaOfImprovement) { this.areaOfImprovement = areaOfImprovement; }
    public String getReportDataJson() { return reportDataJson; }
    public void setReportDataJson(String reportDataJson) { this.reportDataJson = reportDataJson; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }

    public static class ReportBuilder {
        private Long id;
        private User user;
        private String reportType;
        private Integer totalInterviewsTaken = 0;
        private Double avgScore = 0.0;
        private Double technicalReadinessPercentage = 0.0;
        private Double behavioralReadinessPercentage = 0.0;
        private String topSkills;
        private String areaOfImprovement;
        private String reportDataJson;
        private LocalDateTime generatedAt;

        public ReportBuilder id(Long id) { this.id = id; return this; }
        public ReportBuilder user(User user) { this.user = user; return this; }
        public ReportBuilder reportType(String reportType) { this.reportType = reportType; return this; }
        public ReportBuilder totalInterviewsTaken(Integer totalInterviewsTaken) { this.totalInterviewsTaken = totalInterviewsTaken; return this; }
        public ReportBuilder avgScore(Double avgScore) { this.avgScore = avgScore; return this; }
        public ReportBuilder technicalReadinessPercentage(Double technicalReadinessPercentage) { this.technicalReadinessPercentage = technicalReadinessPercentage; return this; }
        public ReportBuilder behavioralReadinessPercentage(Double behavioralReadinessPercentage) { this.behavioralReadinessPercentage = behavioralReadinessPercentage; return this; }
        public ReportBuilder topSkills(String topSkills) { this.topSkills = topSkills; return this; }
        public ReportBuilder areaOfImprovement(String areaOfImprovement) { this.areaOfImprovement = areaOfImprovement; return this; }
        public ReportBuilder reportDataJson(String reportDataJson) { this.reportDataJson = reportDataJson; return this; }
        public ReportBuilder generatedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; return this; }
        public Report build() {
            return new Report(id, user, reportType, totalInterviewsTaken, avgScore, technicalReadinessPercentage, behavioralReadinessPercentage, topSkills, areaOfImprovement, reportDataJson, generatedAt);
        }
    }
}
