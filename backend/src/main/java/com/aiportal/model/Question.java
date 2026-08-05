package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "questions")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_id")
    @JsonIgnoreProperties({"user", "questions", "answers"})
    private Interview interview;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 20)
    private String difficulty;

    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;

    @Column(name = "ideal_answer", columnDefinition = "TEXT")
    private String idealAnswer;

    @Column(name = "key_points", columnDefinition = "TEXT")
    private String keyPoints;

    @Column(name = "is_saved")
    private Boolean isSaved = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Question() {}

    public Question(Long id, Interview interview, String category, String difficulty, String questionText, String idealAnswer, String keyPoints, Boolean isSaved, LocalDateTime createdAt) {
        this.id = id;
        this.interview = interview;
        this.category = category;
        this.difficulty = difficulty;
        this.questionText = questionText;
        this.idealAnswer = idealAnswer;
        this.keyPoints = keyPoints;
        this.isSaved = isSaved != null ? isSaved : false;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static QuestionBuilder builder() { return new QuestionBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Interview getInterview() { return interview; }
    public void setInterview(Interview interview) { this.interview = interview; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public String getIdealAnswer() { return idealAnswer; }
    public void setIdealAnswer(String idealAnswer) { this.idealAnswer = idealAnswer; }
    public String getKeyPoints() { return keyPoints; }
    public void setKeyPoints(String keyPoints) { this.keyPoints = keyPoints; }
    public Boolean getIsSaved() { return isSaved; }
    public void setIsSaved(Boolean isSaved) { this.isSaved = isSaved; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class QuestionBuilder {
        private Long id;
        private Interview interview;
        private String category;
        private String difficulty;
        private String questionText;
        private String idealAnswer;
        private String keyPoints;
        private Boolean isSaved = false;
        private LocalDateTime createdAt;

        public QuestionBuilder id(Long id) { this.id = id; return this; }
        public QuestionBuilder interview(Interview interview) { this.interview = interview; return this; }
        public QuestionBuilder category(String category) { this.category = category; return this; }
        public QuestionBuilder difficulty(String difficulty) { this.difficulty = difficulty; return this; }
        public QuestionBuilder questionText(String questionText) { this.questionText = questionText; return this; }
        public QuestionBuilder idealAnswer(String idealAnswer) { this.idealAnswer = idealAnswer; return this; }
        public QuestionBuilder keyPoints(String keyPoints) { this.keyPoints = keyPoints; return this; }
        public QuestionBuilder isSaved(Boolean isSaved) { this.isSaved = isSaved; return this; }
        public QuestionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Question build() {
            return new Question(id, interview, category, difficulty, questionText, idealAnswer, keyPoints, isSaved, createdAt);
        }
    }
}
