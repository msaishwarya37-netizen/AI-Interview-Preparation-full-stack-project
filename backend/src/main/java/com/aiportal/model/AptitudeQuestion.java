package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "aptitude_questions")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class AptitudeQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 50)
    private String category; // QUANTITATIVE, LOGICAL, VERBAL, DATA_INTERPRETATION

    @Column(nullable = false, length = 100)
    private String topic; // PROBABILITY, PERMUTATIONS, SPEED_DISTANCE, PROFIT_LOSS, SYLLOGISMS, etc.

    @Column(nullable = false, length = 20)
    private String difficulty; // EASY, MEDIUM, HARD

    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;

    @Column(name = "option_a", nullable = false, length = 500)
    private String optionA;

    @Column(name = "option_b", nullable = false, length = 500)
    private String optionB;

    @Column(name = "option_c", nullable = false, length = 500)
    private String optionC;

    @Column(name = "option_d", nullable = false, length = 500)
    private String optionD;

    @Column(name = "correct_option", nullable = false, length = 10)
    private String correctOption; // A, B, C, D

    @Column(columnDefinition = "TEXT")
    private String explanation;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public AptitudeQuestion() {}

    public AptitudeQuestion(Long id, String title, String category, String topic, String difficulty, String questionText, String optionA, String optionB, String optionC, String optionD, String correctOption, String explanation, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.topic = topic;
        this.difficulty = difficulty;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
        this.explanation = explanation;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static AptitudeQuestionBuilder builder() { return new AptitudeQuestionBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public String getOptionA() { return optionA; }
    public void setOptionA(String optionA) { this.optionA = optionA; }
    public String getOptionB() { return optionB; }
    public void setOptionB(String optionB) { this.optionB = optionB; }
    public String getOptionC() { return optionC; }
    public void setOptionC(String optionC) { this.optionC = optionC; }
    public String getOptionD() { return optionD; }
    public void setOptionD(String optionD) { this.optionD = optionD; }
    public String getCorrectOption() { return correctOption; }
    public void setCorrectOption(String correctOption) { this.correctOption = correctOption; }
    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class AptitudeQuestionBuilder {
        private Long id;
        private String title;
        private String category;
        private String topic;
        private String difficulty;
        private String questionText;
        private String optionA;
        private String optionB;
        private String optionC;
        private String optionD;
        private String correctOption;
        private String explanation;
        private LocalDateTime createdAt;

        public AptitudeQuestionBuilder id(Long id) { this.id = id; return this; }
        public AptitudeQuestionBuilder title(String title) { this.title = title; return this; }
        public AptitudeQuestionBuilder category(String category) { this.category = category; return this; }
        public AptitudeQuestionBuilder topic(String topic) { this.topic = topic; return this; }
        public AptitudeQuestionBuilder difficulty(String difficulty) { this.difficulty = difficulty; return this; }
        public AptitudeQuestionBuilder questionText(String questionText) { this.questionText = questionText; return this; }
        public AptitudeQuestionBuilder optionA(String optionA) { this.optionA = optionA; return this; }
        public AptitudeQuestionBuilder optionB(String optionB) { this.optionB = optionB; return this; }
        public AptitudeQuestionBuilder optionC(String optionC) { this.optionC = optionC; return this; }
        public AptitudeQuestionBuilder optionD(String optionD) { this.optionD = optionD; return this; }
        public AptitudeQuestionBuilder correctOption(String correctOption) { this.correctOption = correctOption; return this; }
        public AptitudeQuestionBuilder explanation(String explanation) { this.explanation = explanation; return this; }
        public AptitudeQuestionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public AptitudeQuestion build() {
            return new AptitudeQuestion(id, title, category, topic, difficulty, questionText, optionA, optionB, optionC, optionD, correctOption, explanation, createdAt);
        }
    }
}
