package com.aiportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "coding_submissions")
public class CodingSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coding_question_id", nullable = false)
    private CodingQuestion codingQuestion;

    @Column(nullable = false, length = 20)
    private String language;

    @Column(name = "code_body", nullable = false, columnDefinition = "TEXT")
    private String codeBody;

    @Column(nullable = false, length = 30)
    private String status;

    @Column(name = "execution_time_ms")
    private Integer executionTimeMs;

    @Column(name = "memory_used_kb")
    private Integer memoryUsedKb;

    @Column(name = "pass_count")
    private Integer passCount = 0;

    @Column(name = "total_test_cases")
    private Integer totalTestCases = 0;

    @Column(name = "error_log", columnDefinition = "TEXT")
    private String errorLog;

    @Column(name = "submitted_at", updatable = false)
    private LocalDateTime submittedAt = LocalDateTime.now();

    public CodingSubmission() {}

    public CodingSubmission(Long id, User user, CodingQuestion codingQuestion, String language, String codeBody, String status, Integer executionTimeMs, Integer memoryUsedKb, Integer passCount, Integer totalTestCases, String errorLog, LocalDateTime submittedAt) {
        this.id = id;
        this.user = user;
        this.codingQuestion = codingQuestion;
        this.language = language;
        this.codeBody = codeBody;
        this.status = status;
        this.executionTimeMs = executionTimeMs;
        this.memoryUsedKb = memoryUsedKb;
        this.passCount = passCount != null ? passCount : 0;
        this.totalTestCases = totalTestCases != null ? totalTestCases : 0;
        this.errorLog = errorLog;
        this.submittedAt = submittedAt != null ? submittedAt : LocalDateTime.now();
    }

    public static CodingSubmissionBuilder builder() { return new CodingSubmissionBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public CodingQuestion getCodingQuestion() { return codingQuestion; }
    public void setCodingQuestion(CodingQuestion codingQuestion) { this.codingQuestion = codingQuestion; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getCodeBody() { return codeBody; }
    public void setCodeBody(String codeBody) { this.codeBody = codeBody; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getExecutionTimeMs() { return executionTimeMs; }
    public void setExecutionTimeMs(Integer executionTimeMs) { this.executionTimeMs = executionTimeMs; }
    public Integer getMemoryUsedKb() { return memoryUsedKb; }
    public void setMemoryUsedKb(Integer memoryUsedKb) { this.memoryUsedKb = memoryUsedKb; }
    public Integer getPassCount() { return passCount; }
    public void setPassCount(Integer passCount) { this.passCount = passCount; }
    public Integer getTotalTestCases() { return totalTestCases; }
    public void setTotalTestCases(Integer totalTestCases) { this.totalTestCases = totalTestCases; }
    public String getErrorLog() { return errorLog; }
    public void setErrorLog(String errorLog) { this.errorLog = errorLog; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public static class CodingSubmissionBuilder {
        private Long id;
        private User user;
        private CodingQuestion codingQuestion;
        private String language;
        private String codeBody;
        private String status;
        private Integer executionTimeMs;
        private Integer memoryUsedKb;
        private Integer passCount = 0;
        private Integer totalTestCases = 0;
        private String errorLog;
        private LocalDateTime submittedAt;

        public CodingSubmissionBuilder id(Long id) { this.id = id; return this; }
        public CodingSubmissionBuilder user(User user) { this.user = user; return this; }
        public CodingSubmissionBuilder codingQuestion(CodingQuestion codingQuestion) { this.codingQuestion = codingQuestion; return this; }
        public CodingSubmissionBuilder language(String language) { this.language = language; return this; }
        public CodingSubmissionBuilder codeBody(String codeBody) { this.codeBody = codeBody; return this; }
        public CodingSubmissionBuilder status(String status) { this.status = status; return this; }
        public CodingSubmissionBuilder executionTimeMs(Integer executionTimeMs) { this.executionTimeMs = executionTimeMs; return this; }
        public CodingSubmissionBuilder memoryUsedKb(Integer memoryUsedKb) { this.memoryUsedKb = memoryUsedKb; return this; }
        public CodingSubmissionBuilder passCount(Integer passCount) { this.passCount = passCount; return this; }
        public CodingSubmissionBuilder totalTestCases(Integer totalTestCases) { this.totalTestCases = totalTestCases; return this; }
        public CodingSubmissionBuilder errorLog(String errorLog) { this.errorLog = errorLog; return this; }
        public CodingSubmissionBuilder submittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; return this; }
        public CodingSubmission build() {
            return new CodingSubmission(id, user, codingQuestion, language, codeBody, status, executionTimeMs, memoryUsedKb, passCount, totalTestCases, errorLog, submittedAt);
        }
    }
}
