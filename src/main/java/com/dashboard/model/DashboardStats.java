package com.dashboard.model;

import java.util.List;
import java.util.Map;

public class DashboardStats {
    private int totalTests;
    private int totalPassed;
    private int totalFailed;
    private int totalSkipped;
    private int totalErrors;
    private double totalDurationSeconds;
    private int passPercent;
    private List<TestSuite> suites;
    private List<TestCase> allTests;
    private Map<String, Long> failureFrequency; // test name -> fail count
    private List<TestCase> slowestTests;

    public int getTotalTests() { return totalTests; }
    public void setTotalTests(int totalTests) { this.totalTests = totalTests; }

    public int getTotalPassed() { return totalPassed; }
    public void setTotalPassed(int totalPassed) { this.totalPassed = totalPassed; }

    public int getTotalFailed() { return totalFailed; }
    public void setTotalFailed(int totalFailed) { this.totalFailed = totalFailed; }

    public int getTotalSkipped() { return totalSkipped; }
    public void setTotalSkipped(int totalSkipped) { this.totalSkipped = totalSkipped; }

    public int getTotalErrors() { return totalErrors; }
    public void setTotalErrors(int totalErrors) { this.totalErrors = totalErrors; }

    public double getTotalDurationSeconds() { return totalDurationSeconds; }
    public void setTotalDurationSeconds(double totalDurationSeconds) { this.totalDurationSeconds = totalDurationSeconds; }

    public int getPassPercent() { return passPercent; }
    public void setPassPercent(int passPercent) { this.passPercent = passPercent; }

    public List<TestSuite> getSuites() { return suites; }
    public void setSuites(List<TestSuite> suites) { this.suites = suites; }

    public List<TestCase> getAllTests() { return allTests; }
    public void setAllTests(List<TestCase> allTests) { this.allTests = allTests; }

    public Map<String, Long> getFailureFrequency() { return failureFrequency; }
    public void setFailureFrequency(Map<String, Long> failureFrequency) { this.failureFrequency = failureFrequency; }

    public List<TestCase> getSlowestTests() { return slowestTests; }
    public void setSlowestTests(List<TestCase> slowestTests) { this.slowestTests = slowestTests; }
}
