package com.dashboard.service;

import com.dashboard.model.DashboardStats;
import com.dashboard.model.TestCase;
import com.dashboard.model.TestSuite;
import com.dashboard.parser.TestReportParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private TestReportParser parser;

    @Value("${reports.directory:test-output/junitreports}")
    private String reportsDirectory;

    public DashboardStats getStats() {
    	System.out.println("Reading reports from: " + new java.io.File(reportsDirectory).getAbsolutePath());
    	List<TestSuite> suites = parser.parseDirectory(reportsDirectory);
    	DashboardStats stats = new DashboardStats();

        List<TestCase> allTests = suites.stream()
                .flatMap(s -> s.getTestCases().stream())
                .collect(Collectors.toList());

        int total = allTests.size();
        int passed = (int) allTests.stream().filter(TestCase::isPassed).count();
        int failed = (int) allTests.stream().filter(t -> "FAIL".equals(t.getStatus())).count();
        int errors = (int) allTests.stream().filter(t -> "ERROR".equals(t.getStatus())).count();
        int skipped = (int) allTests.stream().filter(TestCase::isSkipped).count();
        double totalDuration = allTests.stream().mapToDouble(TestCase::getDurationSeconds).sum();

        stats.setTotalTests(total);
        stats.setTotalPassed(passed);
        stats.setTotalFailed(failed + errors);
        stats.setTotalSkipped(skipped);
        stats.setTotalErrors(errors);
        stats.setTotalDurationSeconds(totalDuration);
        stats.setPassPercent(total == 0 ? 0 : (int) Math.round((passed * 100.0) / total));
        stats.setSuites(suites);
        stats.setAllTests(allTests);

        // Failure frequency: how many times each test name failed across suites
        Map<String, Long> failFreq = allTests.stream()
                .filter(TestCase::isFailed)
                .collect(Collectors.groupingBy(
                        t -> t.getClassName() + "." + t.getName(),
                        Collectors.counting()
                ));
        // Sort by frequency descending
        Map<String, Long> sortedFailFreq = failFreq.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        stats.setFailureFrequency(sortedFailFreq);

        // Slowest tests (top 5, exclude config methods)
        List<TestCase> slowest = allTests.stream()
                .filter(t -> t.getDurationSeconds() > 0)
                .sorted(Comparator.comparingDouble(TestCase::getDurationSeconds).reversed())
                .limit(5)
                .collect(Collectors.toList());
        stats.setSlowestTests(slowest);

        return stats;
    }

    public String getReportsDirectory() {
        return reportsDirectory;
    }
}
