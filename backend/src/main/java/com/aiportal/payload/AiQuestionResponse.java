package com.aiportal.payload;

import java.util.List;

public class AiQuestionResponse {
    private String category;
    private String difficulty;
    private String targetRole;
    private String targetCompany;
    private List<QuestionItem> questions;

    public AiQuestionResponse() {}

    public AiQuestionResponse(String category, String difficulty, String targetRole, String targetCompany, List<QuestionItem> questions) {
        this.category = category;
        this.difficulty = difficulty;
        this.targetRole = targetRole;
        this.targetCompany = targetCompany;
        this.questions = questions;
    }

    public static AiQuestionResponseBuilder builder() { return new AiQuestionResponseBuilder(); }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getTargetRole() { return targetRole; }
    public void setTargetRole(String targetRole) { this.targetRole = targetRole; }
    public String getTargetCompany() { return targetCompany; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }
    public List<QuestionItem> getQuestions() { return questions; }
    public void setQuestions(List<QuestionItem> questions) { this.questions = questions; }

    public static class AiQuestionResponseBuilder {
        private String category;
        private String difficulty;
        private String targetRole;
        private String targetCompany;
        private List<QuestionItem> questions;

        public AiQuestionResponseBuilder category(String category) { this.category = category; return this; }
        public AiQuestionResponseBuilder difficulty(String difficulty) { this.difficulty = difficulty; return this; }
        public AiQuestionResponseBuilder targetRole(String targetRole) { this.targetRole = targetRole; return this; }
        public AiQuestionResponseBuilder targetCompany(String targetCompany) { this.targetCompany = targetCompany; return this; }
        public AiQuestionResponseBuilder questions(List<QuestionItem> questions) { this.questions = questions; return this; }
        public AiQuestionResponse build() {
            return new AiQuestionResponse(category, difficulty, targetRole, targetCompany, questions);
        }
    }

    public static class QuestionItem {
        private Long id;
        private String questionText;
        private String idealAnswer;
        private String keyPoints;

        public QuestionItem() {}

        public QuestionItem(Long id, String questionText, String idealAnswer, String keyPoints) {
            this.id = id;
            this.questionText = questionText;
            this.idealAnswer = idealAnswer;
            this.keyPoints = keyPoints;
        }

        public static QuestionItemBuilder builder() { return new QuestionItemBuilder(); }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getQuestionText() { return questionText; }
        public void setQuestionText(String questionText) { this.questionText = questionText; }
        public String getIdealAnswer() { return idealAnswer; }
        public void setIdealAnswer(String idealAnswer) { this.idealAnswer = idealAnswer; }
        public String getKeyPoints() { return keyPoints; }
        public void setKeyPoints(String keyPoints) { this.keyPoints = keyPoints; }

        public static class QuestionItemBuilder {
            private Long id;
            private String questionText;
            private String idealAnswer;
            private String keyPoints;

            public QuestionItemBuilder id(Long id) { this.id = id; return this; }
            public QuestionItemBuilder questionText(String questionText) { this.questionText = questionText; return this; }
            public QuestionItemBuilder idealAnswer(String idealAnswer) { this.idealAnswer = idealAnswer; return this; }
            public QuestionItemBuilder keyPoints(String keyPoints) { this.keyPoints = keyPoints; return this; }
            public QuestionItem build() {
                return new QuestionItem(id, questionText, idealAnswer, keyPoints);
            }
        }
    }
}
