package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aptitude_submissions")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class AptitudeSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties({"password", "resumes", "interviews", "submissions", "roles"})
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aptitude_question_id", nullable = false)
    private AptitudeQuestion aptitudeQuestion;

    @Column(name = "selected_option", nullable = false, length = 10)
    private String selectedOption;

    @Column(name = "is_correct", nullable = false)
    private Boolean isCorrect;

    @Column(name = "submitted_at", updatable = false)
    private LocalDateTime submittedAt = LocalDateTime.now();

    public AptitudeSubmission() {}

    public AptitudeSubmission(Long id, User user, AptitudeQuestion aptitudeQuestion, String selectedOption, Boolean isCorrect, LocalDateTime submittedAt) {
        this.id = id;
        this.user = user;
        this.aptitudeQuestion = aptitudeQuestion;
        this.selectedOption = selectedOption;
        this.isCorrect = isCorrect;
        this.submittedAt = submittedAt != null ? submittedAt : LocalDateTime.now();
    }

    public static AptitudeSubmissionBuilder builder() { return new AptitudeSubmissionBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public AptitudeQuestion getAptitudeQuestion() { return aptitudeQuestion; }
    public void setAptitudeQuestion(AptitudeQuestion aptitudeQuestion) { this.aptitudeQuestion = aptitudeQuestion; }
    public String getSelectedOption() { return selectedOption; }
    public void setSelectedOption(String selectedOption) { this.selectedOption = selectedOption; }
    public Boolean getIsCorrect() { return isCorrect; }
    public void setIsCorrect(Boolean isCorrect) { this.isCorrect = isCorrect; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public static class AptitudeSubmissionBuilder {
        private Long id;
        private User user;
        private AptitudeQuestion aptitudeQuestion;
        private String selectedOption;
        private Boolean isCorrect;
        private LocalDateTime submittedAt;

        public AptitudeSubmissionBuilder id(Long id) { this.id = id; return this; }
        public AptitudeSubmissionBuilder user(User user) { this.user = user; return this; }
        public AptitudeSubmissionBuilder aptitudeQuestion(AptitudeQuestion aptitudeQuestion) { this.aptitudeQuestion = aptitudeQuestion; return this; }
        public AptitudeSubmissionBuilder selectedOption(String selectedOption) { this.selectedOption = selectedOption; return this; }
        public AptitudeSubmissionBuilder isCorrect(Boolean isCorrect) { this.isCorrect = isCorrect; return this; }
        public AptitudeSubmissionBuilder submittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; return this; }
        public AptitudeSubmission build() {
            return new AptitudeSubmission(id, user, aptitudeQuestion, selectedOption, isCorrect, submittedAt);
        }
    }
}
