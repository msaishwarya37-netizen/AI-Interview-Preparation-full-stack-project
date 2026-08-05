package com.aiportal.payload;

import jakarta.validation.constraints.NotNull;

public class SubmitAnswerRequest {
    @NotNull
    private Long interviewId;

    @NotNull
    private Long questionId;

    private String userAnswer;
    private String voiceAudioUrl;

    public SubmitAnswerRequest() {}

    public Long getInterviewId() { return interviewId; }
    public void setInterviewId(Long interviewId) { this.interviewId = interviewId; }
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public String getUserAnswer() { return userAnswer; }
    public void setUserAnswer(String userAnswer) { this.userAnswer = userAnswer; }
    public String getVoiceAudioUrl() { return voiceAudioUrl; }
    public void setVoiceAudioUrl(String voiceAudioUrl) { this.voiceAudioUrl = voiceAudioUrl; }
}
