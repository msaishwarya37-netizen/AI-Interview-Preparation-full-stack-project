package com.aiportal.payload;

import jakarta.validation.constraints.NotBlank;

public class StartInterviewRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String category;

    @NotBlank
    private String difficulty;

    private String targetCompany;
    private Integer durationMinutes = 30;
    private Integer totalQuestions = 5;

    public StartInterviewRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getTargetCompany() { return targetCompany; }
    public void setTargetCompany(String targetCompany) { this.targetCompany = targetCompany; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public Integer getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(Integer totalQuestions) { this.totalQuestions = totalQuestions; }
}
