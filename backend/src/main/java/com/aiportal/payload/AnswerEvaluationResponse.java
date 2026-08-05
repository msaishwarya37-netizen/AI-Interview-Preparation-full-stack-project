package com.aiportal.payload;

public class AnswerEvaluationResponse {
    private Long answerId;
    private Long questionId;
    private Double score;
    private Double technicalAccuracy;
    private Double clarityScore;
    private String aiFeedback;
    private String strengths;
    private String weaknesses;
    private String improvementTips;

    public AnswerEvaluationResponse() {}

    public AnswerEvaluationResponse(Long answerId, Long questionId, Double score, Double technicalAccuracy, Double clarityScore, String aiFeedback, String strengths, String weaknesses, String improvementTips) {
        this.answerId = answerId;
        this.questionId = questionId;
        this.score = score;
        this.technicalAccuracy = technicalAccuracy;
        this.clarityScore = clarityScore;
        this.aiFeedback = aiFeedback;
        this.strengths = strengths;
        this.weaknesses = weaknesses;
        this.improvementTips = improvementTips;
    }

    public static AnswerEvaluationResponseBuilder builder() { return new AnswerEvaluationResponseBuilder(); }

    public Long getAnswerId() { return answerId; }
    public void setAnswerId(Long answerId) { this.answerId = answerId; }
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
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

    public static class AnswerEvaluationResponseBuilder {
        private Long answerId;
        private Long questionId;
        private Double score;
        private Double technicalAccuracy;
        private Double clarityScore;
        private String aiFeedback;
        private String strengths;
        private String weaknesses;
        private String improvementTips;

        public AnswerEvaluationResponseBuilder answerId(Long answerId) { this.answerId = answerId; return this; }
        public AnswerEvaluationResponseBuilder questionId(Long questionId) { this.questionId = questionId; return this; }
        public AnswerEvaluationResponseBuilder score(Double score) { this.score = score; return this; }
        public AnswerEvaluationResponseBuilder technicalAccuracy(Double technicalAccuracy) { this.technicalAccuracy = technicalAccuracy; return this; }
        public AnswerEvaluationResponseBuilder clarityScore(Double clarityScore) { this.clarityScore = clarityScore; return this; }
        public AnswerEvaluationResponseBuilder aiFeedback(String aiFeedback) { this.aiFeedback = aiFeedback; return this; }
        public AnswerEvaluationResponseBuilder strengths(String strengths) { this.strengths = strengths; return this; }
        public AnswerEvaluationResponseBuilder weaknesses(String weaknesses) { this.weaknesses = weaknesses; return this; }
        public AnswerEvaluationResponseBuilder improvementTips(String improvementTips) { this.improvementTips = improvementTips; return this; }
        public AnswerEvaluationResponse build() {
            return new AnswerEvaluationResponse(answerId, questionId, score, technicalAccuracy, clarityScore, aiFeedback, strengths, weaknesses, improvementTips);
        }
    }
}
