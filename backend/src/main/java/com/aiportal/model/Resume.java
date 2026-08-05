package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties({"password", "resumes", "interviews", "submissions", "roles"})
    private User user;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_url", nullable = false, length = 500)
    private String fileUrl;

    @Column(name = "cloudinary_public_id")
    private String cloudinaryPublicId;

    @Column(name = "extracted_text", columnDefinition = "TEXT")
    private String extractedText;

    @Column(name = "extracted_skills", columnDefinition = "TEXT")
    private String extractedSkills;

    @Column(name = "parsed_summary", columnDefinition = "TEXT")
    private String parsedSummary;

    @Column(name = "ats_score")
    private Integer atsScore = 75;

    @Column(name = "ats_feedback", columnDefinition = "TEXT")
    private String atsFeedback;

    @Column(name = "improvement_tips", columnDefinition = "TEXT")
    private String improvementTips;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Resume() {}

    public Resume(Long id, User user, String fileName, String fileUrl, String cloudinaryPublicId, String extractedText, String extractedSkills, String parsedSummary, Integer atsScore, String atsFeedback, String improvementTips, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.cloudinaryPublicId = cloudinaryPublicId;
        this.extractedText = extractedText;
        this.extractedSkills = extractedSkills;
        this.parsedSummary = parsedSummary;
        this.atsScore = atsScore != null ? atsScore : 75;
        this.atsFeedback = atsFeedback;
        this.improvementTips = improvementTips;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static ResumeBuilder builder() { return new ResumeBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    public String getCloudinaryPublicId() { return cloudinaryPublicId; }
    public void setCloudinaryPublicId(String cloudinaryPublicId) { this.cloudinaryPublicId = cloudinaryPublicId; }
    public String getExtractedText() { return extractedText; }
    public void setExtractedText(String extractedText) { this.extractedText = extractedText; }
    public String getExtractedSkills() { return extractedSkills; }
    public void setExtractedSkills(String extractedSkills) { this.extractedSkills = extractedSkills; }
    public String getParsedSummary() { return parsedSummary; }
    public void setParsedSummary(String parsedSummary) { this.parsedSummary = parsedSummary; }
    public Integer getAtsScore() { return atsScore; }
    public void setAtsScore(Integer atsScore) { this.atsScore = atsScore; }
    public String getAtsFeedback() { return atsFeedback; }
    public void setAtsFeedback(String atsFeedback) { this.atsFeedback = atsFeedback; }
    public String getImprovementTips() { return improvementTips; }
    public void setImprovementTips(String improvementTips) { this.improvementTips = improvementTips; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class ResumeBuilder {
        private Long id;
        private User user;
        private String fileName;
        private String fileUrl;
        private String cloudinaryPublicId;
        private String extractedText;
        private String extractedSkills;
        private String parsedSummary;
        private Integer atsScore = 75;
        private String atsFeedback;
        private String improvementTips;
        private LocalDateTime createdAt;

        public ResumeBuilder id(Long id) { this.id = id; return this; }
        public ResumeBuilder user(User user) { this.user = user; return this; }
        public ResumeBuilder fileName(String fileName) { this.fileName = fileName; return this; }
        public ResumeBuilder fileUrl(String fileUrl) { this.fileUrl = fileUrl; return this; }
        public ResumeBuilder cloudinaryPublicId(String cloudinaryPublicId) { this.cloudinaryPublicId = cloudinaryPublicId; return this; }
        public ResumeBuilder extractedText(String extractedText) { this.extractedText = extractedText; return this; }
        public ResumeBuilder extractedSkills(String extractedSkills) { this.extractedSkills = extractedSkills; return this; }
        public ResumeBuilder parsedSummary(String parsedSummary) { this.parsedSummary = parsedSummary; return this; }
        public ResumeBuilder atsScore(Integer atsScore) { this.atsScore = atsScore; return this; }
        public ResumeBuilder atsFeedback(String atsFeedback) { this.atsFeedback = atsFeedback; return this; }
        public ResumeBuilder improvementTips(String improvementTips) { this.improvementTips = improvementTips; return this; }
        public ResumeBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Resume build() {
            return new Resume(id, user, fileName, fileUrl, cloudinaryPublicId, extractedText, extractedSkills, parsedSummary, atsScore, atsFeedback, improvementTips, createdAt);
        }
    }
}
