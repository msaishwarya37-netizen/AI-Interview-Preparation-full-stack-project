package com.aiportal.payload;

public class CodeExecutionResult {
    private Long submissionId;
    private String status;
    private Integer passCount;
    private Integer totalTestCases;
    private Integer executionTimeMs;
    private Integer memoryUsedKb;
    private String errorLog;
    private String output;

    public CodeExecutionResult() {}

    public CodeExecutionResult(Long submissionId, String status, Integer passCount, Integer totalTestCases, Integer executionTimeMs, Integer memoryUsedKb, String errorLog, String output) {
        this.submissionId = submissionId;
        this.status = status;
        this.passCount = passCount;
        this.totalTestCases = totalTestCases;
        this.executionTimeMs = executionTimeMs;
        this.memoryUsedKb = memoryUsedKb;
        this.errorLog = errorLog;
        this.output = output;
    }

    public static CodeExecutionResultBuilder builder() { return new CodeExecutionResultBuilder(); }

    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getPassCount() { return passCount; }
    public void setPassCount(Integer passCount) { this.passCount = passCount; }
    public Integer getTotalTestCases() { return totalTestCases; }
    public void setTotalTestCases(Integer totalTestCases) { this.totalTestCases = totalTestCases; }
    public Integer getExecutionTimeMs() { return executionTimeMs; }
    public void setExecutionTimeMs(Integer executionTimeMs) { this.executionTimeMs = executionTimeMs; }
    public Integer getMemoryUsedKb() { return memoryUsedKb; }
    public void setMemoryUsedKb(Integer memoryUsedKb) { this.memoryUsedKb = memoryUsedKb; }
    public String getErrorLog() { return errorLog; }
    public void setErrorLog(String errorLog) { this.errorLog = errorLog; }
    public String getOutput() { return output; }
    public void setOutput(String output) { this.output = output; }

    public static class CodeExecutionResultBuilder {
        private Long submissionId;
        private String status;
        private Integer passCount;
        private Integer totalTestCases;
        private Integer executionTimeMs;
        private Integer memoryUsedKb;
        private String errorLog;
        private String output;

        public CodeExecutionResultBuilder submissionId(Long submissionId) { this.submissionId = submissionId; return this; }
        public CodeExecutionResultBuilder status(String status) { this.status = status; return this; }
        public CodeExecutionResultBuilder passCount(Integer passCount) { this.passCount = passCount; return this; }
        public CodeExecutionResultBuilder totalTestCases(Integer totalTestCases) { this.totalTestCases = totalTestCases; return this; }
        public CodeExecutionResultBuilder executionTimeMs(Integer executionTimeMs) { this.executionTimeMs = executionTimeMs; return this; }
        public CodeExecutionResultBuilder memoryUsedKb(Integer memoryUsedKb) { this.memoryUsedKb = memoryUsedKb; return this; }
        public CodeExecutionResultBuilder errorLog(String errorLog) { this.errorLog = errorLog; return this; }
        public CodeExecutionResultBuilder output(String output) { this.output = output; return this; }
        public CodeExecutionResult build() {
            return new CodeExecutionResult(submissionId, status, passCount, totalTestCases, executionTimeMs, memoryUsedKb, errorLog, output);
        }
    }
}
