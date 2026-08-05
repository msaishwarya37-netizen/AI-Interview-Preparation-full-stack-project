package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties({"password", "resumes", "interviews", "submissions", "roles"})
    private User user;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 20)
    private String difficulty;

    @Column(name = "target_company")
    private String targetCompany;

    @Column(length = 20)
    private String status = "IN_PROGRESS";

    @Column(name = "duration_minutes")
    private Integer durationMinutes = 30;

    @Column(name = "total_questions")
    private Integer totalQuestions = 5;

    @Column(name = "overall_score")
    private Double overallScore = 0.0;

    @Column(name = "feedback_summary", columnDefinition = "TEXT")
    private String feedbackSummary;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    public Interview() {}

    public Interview(Long id, User user, String title, String category, String difficulty, String targetCompany, String status, Integer durationMinutes, Integer totalQuestions, Double overallScore, String feedbackSummary, LocalDateTime createdAt, LocalDateTime completedAt) {
        this.id = id;
        this.user = user;
        this.title = title;
        this.category = category;
        this.difficulty = difficulty;
        this.targetCompany = targetCompany;
        this.status = status != null ? status : "IN_PROGRESS";
        this.durationMinutes = durationMinutes != null ? durationMinutes : 30;
        this.totalQuestions = totalQuestions != null ? totalQuestions : 5;
        this.overallScore = overallScore != null ? overallScore : 0.0;
        this.feedbackSummary = feedbackSummary;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.completedAt = completedAt;
    }

    public static InterviewBuilder builder() { return new InterviewBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getTargetCompany() { return targetCompany; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public Integer getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(Integer totalQuestions) { this.totalQuestions = totalQuestions; }
    public Double getOverallScore() { return overallScore; }
    public void setOverallScore(Double overallScore) { this.overallScore = overallScore; }
    public String getFeedbackSummary() { return feedbackSummary; }
    public void setFeedbackSummary(String feedbackSummary) { this.feedbackSummary = feedbackSummary; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public static class InterviewBuilder {
        private Long id;
        private User user;
        private String title;
        private String category;
        private String difficulty;
        private String targetCompany;
        private String status = "IN_PROGRESS";
        private Integer durationMinutes = 30;
        private Integer totalQuestions = 5;
        private Double overallScore = 0.0;
        private String feedbackSummary;
        private LocalDateTime createdAt;
        private LocalDateTime completedAt;

        public InterviewBuilder id(Long id) { this.id = id; return this; }
        public InterviewBuilder user(User user) { this.user = user; return this; }
        public InterviewBuilder title(String title) { this.title = title; return this; }
        public InterviewBuilder category(String category) { this.category = category; return this; }
        public InterviewBuilder difficulty(String difficulty) { this.difficulty = difficulty; return this; }
        public InterviewBuilder targetCompany(String targetCompany) { this.targetCompany = targetCompany; return this; }
        public InterviewBuilder status(String status) { this.status = status; return this; }
        public InterviewBuilder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public InterviewBuilder totalQuestions(Integer totalQuestions) { this.totalQuestions = totalQuestions; return this; }
        public InterviewBuilder overallScore(Double overallScore) { this.overallScore = overallScore; return this; }
        public InterviewBuilder feedbackSummary(String feedbackSummary) { this.feedbackSummary = feedbackSummary; return this; }
        public InterviewBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public InterviewBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }
        public Interview build() {
            return new Interview(id, user, title, category, difficulty, targetCompany, status, durationMinutes, totalQuestions, overallScore, feedbackSummary, createdAt, completedAt);
        }
    }
}
