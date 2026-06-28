# TestIQ — Test Intelligence Dashboard

A **Spring Boot web application** that parses TestNG JUnit XML reports and visualizes automation test results as a real-time intelligence dashboard.

Built independently during my QA internship to bridge the gap between test execution and actionable insight.

---

## Why I Built This

During my internship I built a Selenium + TestNG automation framework from scratch. After every test run, results were scattered across raw XML files and TestNG's default HTML report — not easy to analyze patterns in. I built TestIQ to solve that: a proper web dashboard that anyone (developers, managers, QA leads) can read at a glance, without opening XML files.

---

## Features

| Page | What it shows |
|---|---|
| **Overview** | Total tests, pass %, pass rate progress bar, per-suite breakdown cards |
| **All Tests** | Complete test table with Pass/Fail/Skip/Error filter buttons |
| **Failure Analysis** | Most frequently failing tests ranked by frequency, slowest tests, expandable stack traces |

---

## Tech Stack

- **Java 17**
- **Spring Boot 3.2** — REST + MVC backend
- **Thymeleaf** — server-side HTML templating
- **Maven** — dependency management and build
- **Java XML DOM Parser** — parses TestNG JUnit report files
- **HTML / CSS / Vanilla JS** — frontend (no external UI framework)

---

## Project Structure

```
test-dashboard/
├── src/main/java/com/dashboard/
│   ├── DashboardApplication.java       # Spring Boot entry point
│   ├── controller/
│   │   └── DashboardController.java    # MVC routes: /, /tests, /failures
│   ├── model/
│   │   ├── TestCase.java               # Single test result
│   │   ├── TestSuite.java              # One XML file's worth of results
│   │   └── DashboardStats.java         # Aggregated stats across all suites
│   ├── parser/
│   │   └── TestReportParser.java       # XML DOM parser for JUnit report format
│   └── service/
│       └── DashboardService.java       # Business logic: aggregation, ranking
├── src/main/resources/
│   ├── templates/                      # Thymeleaf HTML templates
│   │   ├── index.html                  # Overview page
│   │   ├── tests.html                  # All tests table
│   │   ├── failures.html               # Failure analysis
│   │   └── fragments.html              # Shared navbar + head
│   ├── static/css/main.css             # Full custom CSS
│   └── application.properties          # Config (port, reports path)
└── pom.xml
```

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps

**1. Clone this repo**
```bash
git clone https://github.com/yourusername/test-dashboard.git
cd test-dashboard
```

**2. Point it at your TestNG reports**

Edit `src/main/resources/application.properties`:
```properties
# Absolute or relative path to your automation project's junitreports folder
reports.directory=../automation/test-output/junitreports
```

**3. Run**
```bash
mvn spring-boot:run
```

**4. Open browser**
```
http://localhost:8080
```

---

## Connection to Automation Framework

This dashboard is designed to work directly with my [Selenium TestNG Automation Framework](../automation/) which generates JUnit XML reports via TestNG's `JUnitReportReporter`.

The parser reads the standard JUnit XML format (`TEST-*.xml` files) — compatible with any TestNG or JUnit project.

---

## Architecture Decisions

**Why Spring Boot?**
Spring Boot is the industry-standard Java web framework. Using it here shows practical backend dev skills, not just test automation.

**Why Thymeleaf over React/Angular?**
Thymeleaf renders server-side — no separate frontend build step, no npm, no CORS. The whole app is one `mvn spring-boot:run`. Simple to run, simple to demo.

**Why DOM XML parser over a library?**
The JUnit XML report format is straightforward. Using Java's built-in `DocumentBuilder` avoids adding unnecessary dependencies and shows understanding of XML fundamentals.

---

## Screenshots

> *(Add screenshots after running the project)*

---

## Author

Intern @ [Company Name] | May 2026  
Automation: Selenium 4 · TestNG 7 · Maven · Java 17  
Dashboard: Spring Boot 3 · Thymeleaf · Maven
