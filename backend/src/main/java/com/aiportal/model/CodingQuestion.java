package com.aiportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "coding_questions")
public class CodingQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, unique = true, length = 200)
    private String slug;

    @Column(nullable = false, length = 50)
    private String topic;

    @Column(nullable = false, length = 20)
    private String difficulty;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "constraints_text", columnDefinition = "TEXT")
    private String constraintsText;

    @Column(name = "starter_code_java", columnDefinition = "TEXT")
    private String starterCodeJava;

    @Column(name = "starter_code_python", columnDefinition = "TEXT")
    private String starterCodePython;

    @Column(name = "starter_code_javascript", columnDefinition = "TEXT")
    private String starterCodeJavascript;

    @Column(name = "sample_input", columnDefinition = "TEXT")
    private String sampleInput;

    @Column(name = "sample_output", columnDefinition = "TEXT")
    private String sampleOutput;

    @Column(name = "test_cases_json", columnDefinition = "TEXT")
    private String testCasesJson;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public CodingQuestion() {}

    public CodingQuestion(Long id, String title, String slug, String topic, String difficulty, String description, String constraintsText, String starterCodeJava, String starterCodePython, String starterCodeJavascript, String sampleInput, String sampleOutput, String testCasesJson, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.slug = slug;
        this.topic = topic;
        this.difficulty = difficulty;
        this.description = description;
        this.constraintsText = constraintsText;
        this.starterCodeJava = starterCodeJava;
        this.starterCodePython = starterCodePython;
        this.starterCodeJavascript = starterCodeJavascript;
        this.sampleInput = sampleInput;
        this.sampleOutput = sampleOutput;
        this.testCasesJson = testCasesJson;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static CodingQuestionBuilder builder() { return new CodingQuestionBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getConstraintsText() { return constraintsText; }
    public void setConstraintsText(String constraintsText) { this.constraintsText = constraintsText; }
    public String getStarterCodeJava() { return starterCodeJava; }
    public void setStarterCodeJava(String starterCodeJava) { this.starterCodeJava = starterCodeJava; }
    public String getStarterCodePython() { return starterCodePython; }
    public void setStarterCodePython(String starterCodePython) { this.starterCodePython = starterCodePython; }
    public String getStarterCodeJavascript() { return starterCodeJavascript; }
    public void setStarterCodeJavascript(String starterCodeJavascript) { this.starterCodeJavascript = starterCodeJavascript; }
    public String getSampleInput() { return sampleInput; }
    public void setSampleInput(String sampleInput) { this.sampleInput = sampleInput; }
    public String getSampleOutput() { return sampleOutput; }
    public void setSampleOutput(String sampleOutput) { this.sampleOutput = sampleOutput; }
    public String getTestCasesJson() { return testCasesJson; }
    public void setTestCasesJson(String testCasesJson) { this.testCasesJson = testCasesJson; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class CodingQuestionBuilder {
        private Long id;
        private String title;
        private String slug;
        private String topic;
        private String difficulty;
        private String description;
        private String constraintsText;
        private String starterCodeJava;
        private String starterCodePython;
        private String starterCodeJavascript;
        private String sampleInput;
        private String sampleOutput;
        private String testCasesJson;
        private LocalDateTime createdAt;

        public CodingQuestionBuilder id(Long id) { this.id = id; return this; }
        public CodingQuestionBuilder title(String title) { this.title = title; return this; }
        public CodingQuestionBuilder slug(String slug) { this.slug = slug; return this; }
        public CodingQuestionBuilder topic(String topic) { this.topic = topic; return this; }
        public CodingQuestionBuilder difficulty(String difficulty) { this.difficulty = difficulty; return this; }
        public CodingQuestionBuilder description(String description) { this.description = description; return this; }
        public CodingQuestionBuilder constraintsText(String constraintsText) { this.constraintsText = constraintsText; return this; }
        public CodingQuestionBuilder starterCodeJava(String starterCodeJava) { this.starterCodeJava = starterCodeJava; return this; }
        public CodingQuestionBuilder starterCodePython(String starterCodePython) { this.starterCodePython = starterCodePython; return this; }
        public CodingQuestionBuilder starterCodeJavascript(String starterCodeJavascript) { this.starterCodeJavascript = starterCodeJavascript; return this; }
        public CodingQuestionBuilder sampleInput(String sampleInput) { this.sampleInput = sampleInput; return this; }
        public CodingQuestionBuilder sampleOutput(String sampleOutput) { this.sampleOutput = sampleOutput; return this; }
        public CodingQuestionBuilder testCasesJson(String testCasesJson) { this.testCasesJson = testCasesJson; return this; }
        public CodingQuestionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CodingQuestion build() {
            return new CodingQuestion(id, title, slug, topic, difficulty, description, constraintsText, starterCodeJava, starterCodePython, starterCodeJavascript, sampleInput, sampleOutput, testCasesJson, createdAt);
        }
    }
}
