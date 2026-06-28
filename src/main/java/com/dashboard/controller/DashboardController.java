package com.dashboard.controller;

import com.dashboard.model.DashboardStats;
import com.dashboard.model.TestCase;
import com.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Page 1: Overview Dashboard
    @GetMapping("/")
    public String index(Model model) {
        DashboardStats stats = dashboardService.getStats();
        model.addAttribute("stats", stats);
        model.addAttribute("page", "dashboard");
        return "index";
    }

    // Page 2: All Tests Table
    @GetMapping("/tests")
    public String tests(@RequestParam(required = false) String status, Model model) {
        DashboardStats stats = dashboardService.getStats();
        List<TestCase> tests = stats.getAllTests();

        if (status != null && !status.isEmpty()) {
            tests = tests.stream()
                    .filter(t -> t.getStatus().equalsIgnoreCase(status))
                    .collect(Collectors.toList());
        }

        model.addAttribute("stats", stats);
        model.addAttribute("tests", tests);
        model.addAttribute("filterStatus", status);
        model.addAttribute("page", "tests");
        return "tests";
    }

    // Page 3: Failure Analysis
    @GetMapping("/failures")
    public String failures(Model model) {
        DashboardStats stats = dashboardService.getStats();
        List<TestCase> failedTests = stats.getAllTests().stream()
                .filter(TestCase::isFailed)
                .collect(Collectors.toList());

        model.addAttribute("stats", stats);
        model.addAttribute("failedTests", failedTests);
        model.addAttribute("failureFrequency", stats.getFailureFrequency());
        model.addAttribute("slowestTests", stats.getSlowestTests());
        model.addAttribute("page", "failures");
        return "failures";
    }
}
