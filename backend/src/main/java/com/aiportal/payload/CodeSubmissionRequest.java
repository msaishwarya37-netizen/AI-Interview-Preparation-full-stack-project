package com.aiportal.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CodeSubmissionRequest {
    @NotNull
    private Long questionId;

    @NotBlank
    private String language;

    @NotBlank
    private String codeBody;

    public CodeSubmissionRequest() {}

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getCodeBody() { return codeBody; }
    public void setCodeBody(String codeBody) { this.codeBody = codeBody; }
}
