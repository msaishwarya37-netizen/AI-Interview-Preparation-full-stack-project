package com.aiportal.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "answers")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_id", nullable = false)
    @JsonIgnoreProperties({"user", "questions", "answers"})
    private Interview interview;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    @JsonIgnoreProperties({"interview"})
    private Question question;

    @Column(name = "user_answer", columnDefinition = "TEXT")
    private String userAnswer;

    @Column(name = "voice_audio_url")
    private String voiceAudioUrl;

    private Double score = 0.0;

    @Column(name = "technical_accuracy")
    private Double technicalAccuracy = 0.0;

    @Column(name = "clarity_score")
    private Double clarityScore = 0.0;

    @Column(name = "ai_feedback", columnDefinition = "TEXT")
    private String aiFeedback;

    @Column(columnDefinition = "TEXT")
    private String strengths;

    @Column(columnDefinition = "TEXT")
    private String weaknesses;

    @Column(name = "improvement_tips", columnDefinition = "TEXT")
    private String improvementTips;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Answer() {}

    public Answer(Long id, Interview interview, Question question, String userAnswer, String voiceAudioUrl, Double score, Double technicalAccuracy, Double clarityScore, String aiFeedback, String strengths, String weaknesses, String improvementTips, LocalDateTime createdAt) {
        this.id = id;
        this.interview = interview;
        this.question = question;
        this.userAnswer = userAnswer;
        this.voiceAudioUrl = voiceAudioUrl;
        this.score = score != null ? score : 0.0;
        this.technicalAccuracy = technicalAccuracy != null ? technicalAccuracy : 0.0;
        this.clarityScore = clarityScore != null ? clarityScore : 0.0;
        this.aiFeedback = aiFeedback;
        this.strengths = strengths;
        this.weaknesses = weaknesses;
        this.improvementTips = improvementTips;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public static AnswerBuilder builder() { return new AnswerBuilder(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Interview getInterview() { return interview; }
    public void setInterview(Interview interview) { this.interview = interview; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
    public String getUserAnswer() { return userAnswer; }
    public void setUserAnswer(String userAnswer) { this.userAnswer = userAnswer; }
    public String getVoiceAudioUrl() { return voiceAudioUrl; }
    public void setVoiceAudioUrl(String voiceAudioUrl) { this.voiceAudioUrl = voiceAudioUrl; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public Double getTechnicalAccuracy() { return technicalAccuracy; }
    public void setTechnicalAccuracy(Double technicalAccuracy) { this.technicalAccuracy = technicalAccuracy; }
    public Double getClarityScore() { return clarityScore; }
    public void setClarityScore(Double clarityScore) { this.clarityScore = clarityScore; }
    public String getAiFeedback() { return aiFeedback; }
    public void setAiFeedback(String aiFeedback) { this.aiFeedback = aiFeedback; }
    public String getStrengths() { return strengths; }
    public void setStrengths(String strengths) { this.strengths = strengths; }
    public String getWeaknesses() { return weaknesses; }
    public void setWeaknesses(String weaknesses) { this.weaknesses = weaknesses; }
    public String getImprovementTips() { return improvementTips; }
    public void setImprovementTips(String improvementTips) { this.improvementTips = improvementTips; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static class AnswerBuilder {
        private Long id;
        private Interview interview;
        private Question question;
        private String userAnswer;
        private String voiceAudioUrl;
        private Double score = 0.0;
        private Double technicalAccuracy = 0.0;
        private Double clarityScore = 0.0;
        private String aiFeedback;
        private String strengths;
        private String weaknesses;
        private String improvementTips;
        private LocalDateTime createdAt;

        public AnswerBuilder id(Long id) { this.id = id; return this; }
        public AnswerBuilder interview(Interview interview) { this.interview = interview; return this; }
        public AnswerBuilder question(Question question) { this.question = question; return this; }
        public AnswerBuilder userAnswer(String userAnswer) { this.userAnswer = userAnswer; return this; }
        public AnswerBuilder voiceAudioUrl(String voiceAudioUrl) { this.voiceAudioUrl = voiceAudioUrl; return this; }
        public AnswerBuilder score(Double score) { this.score = score; return this; }
        public AnswerBuilder technicalAccuracy(Double technicalAccuracy) { this.technicalAccuracy = technicalAccuracy; return this; }
        public AnswerBuilder clarityScore(Double clarityScore) { this.clarityScore = clarityScore; return this; }
        public AnswerBuilder aiFeedback(String aiFeedback) { this.aiFeedback = aiFeedback; return this; }
        public AnswerBuilder strengths(String strengths) { this.strengths = strengths; return this; }
        public AnswerBuilder weaknesses(String weaknesses) { this.weaknesses = weaknesses; return this; }
        public AnswerBuilder improvementTips(String improvementTips) { this.improvementTips = improvementTips; return this; }
        public AnswerBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Answer build() {
            return new Answer(id, interview, question, userAnswer, voiceAudioUrl, score, technicalAccuracy, clarityScore, aiFeedback, strengths, weaknesses, improvementTips, createdAt);
        }
    }
}
