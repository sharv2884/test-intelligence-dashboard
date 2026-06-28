package com.dashboard.model;

public class TestCase {
    private String name;
    private String className;
    private String status; // PASS, FAIL, SKIP, ERROR
    private double durationSeconds;
    private String failureMessage;
    private String stackTrace;
    private String suiteName;

    public TestCase() {}

    public TestCase(String name, String className, String status,
                    double durationSeconds, String failureMessage,
                    String stackTrace, String suiteName) {
        this.name = name;
        this.className = className;
        this.status = status;
        this.durationSeconds = durationSeconds;
        this.failureMessage = failureMessage;
        this.stackTrace = stackTrace;
        this.suiteName = suiteName;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(double durationSeconds) { this.durationSeconds = durationSeconds; }

    public String getFailureMessage() { return failureMessage; }
    public void setFailureMessage(String failureMessage) { this.failureMessage = failureMessage; }

    public String getStackTrace() { return stackTrace; }
    public void setStackTrace(String stackTrace) { this.stackTrace = stackTrace; }

    public String getSuiteName() { return suiteName; }
    public void setSuiteName(String suiteName) { this.suiteName = suiteName; }

    public boolean isPassed() { return "PASS".equals(status); }
    public boolean isFailed() { return "FAIL".equals(status) || "ERROR".equals(status); }
    public boolean isSkipped() { return "SKIP".equals(status); }
}
