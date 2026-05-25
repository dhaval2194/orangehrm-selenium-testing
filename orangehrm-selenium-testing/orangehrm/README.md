# 🧪 Web Application Testing – OrangeHRM

![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=flat-square&logo=selenium)
![Java](https://img.shields.io/badge/Java-Testing-ED8B00?style=flat-square&logo=java)
![TestNG](https://img.shields.io/badge/TestNG-Framework-FF6C37?style=flat-square)
![Test Cases](https://img.shields.io/badge/Test%20Cases-40%2B-blue?style=flat-square)
![Coverage](https://img.shields.io/badge/Coverage-100%25%20Core%20Modules-brightgreen?style=flat-square)
![Type](https://img.shields.io/badge/Testing-Manual%20%26%20Automation-purple?style=flat-square)

> A comprehensive QA testing project for [OrangeHRM](https://opensource-demo.orangehrmlive.com/) — an open-source HR management system. Includes 40+ manual test cases, Selenium WebDriver automation scripts, defect reports, and regression test results across core HR modules.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Modules Tested](#modules-tested)
- [Test Summary](#test-summary)
- [Project Structure](#project-structure)
- [Test Cases](#test-cases)
- [Bug Reports](#bug-reports)
- [Automation Setup](#automation-setup)
- [Tools Used](#tools-used)
- [Author](#author)

---

## Overview

OrangeHRM is a widely used HR management platform used in real enterprise environments. This project covers end-to-end manual and automated testing of its core HR modules including Login, Employee Management, Leave, and Recruitment — validating both functional correctness and system stability after new builds.

---

## Modules Tested

| Module | Test Type | Test Cases | Status |
|--------|-----------|------------|--------|
| Login & Authentication | Manual + Automation | 8 | ✅ Complete |
| Employee Management (PIM) | Manual + Automation | 10 | ✅ Complete |
| Leave Management | Manual | 8 | ✅ Complete |
| Recruitment | Manual | 7 | ✅ Complete |
| Admin – User Management | Manual | 5 | ✅ Complete |
| Dashboard | Manual | 4 | ✅ Complete |
| **Total** | | **42** | ✅ |

---

## Test Summary

| Metric | Value |
|--------|-------|
| Total Test Cases | 42 |
| Passed | 38 |
| Failed | 3 |
| Blocked | 1 |
| Test Coverage | 100% of core functionalities |
| Defects Logged | 5 |
| Testing Types | Functional, Regression, Smoke, Sanity |
| Defect Tools | Mantis, TestLink |

---

## Project Structure

```
orangehrm-selenium-testing/
│
├── src/test/java/
│   ├── tests/
│   │   ├── LoginTest.java           — Login module automation
│   │   ├── EmployeeTest.java        — PIM module automation
│   │   └── BaseTest.java            — WebDriver setup & teardown
│   └── utils/
│       └── DriverManager.java       — Browser driver utility
│
├── test-cases/
│   ├── TC_Login_Module.md           — 8 login test cases
│   ├── TC_Employee_Module.md        — 10 PIM test cases
│   ├── TC_Leave_Module.md           — 8 leave test cases
│   ├── TC_Recruitment_Module.md     — 7 recruitment test cases
│   └── TC_Admin_Module.md           — 5 admin test cases
│
├── bug-reports/
│   └── Bug_Report_Log.md            — 5 defects with full details
│
├── reports/
│   └── TestNG_Report_Summary.md     — Test execution summary
│
├── testng.xml                       — TestNG suite configuration
└── README.md
```

---

## Test Cases

Sample test cases from the Login module:

| TC ID | Test Case | Steps | Expected Result | Status |
|-------|-----------|-------|-----------------|--------|
| TC_LGN_001 | Valid login | Enter admin/admin123, click Login | Dashboard loads | ✅ Pass |
| TC_LGN_002 | Invalid password | Enter wrong password | Error message shown | ✅ Pass |
| TC_LGN_003 | Empty username | Leave username blank, click Login | Validation error | ✅ Pass |
| TC_LGN_004 | Empty password | Leave password blank, click Login | Validation error | ✅ Pass |
| TC_LGN_005 | SQL injection | Enter `' OR 1=1 --` in username | Login rejected | ✅ Pass |
| TC_LGN_006 | Locked account | Exceed 5 failed attempts | Account locked message | ❌ Fail |
| TC_LGN_007 | Remember me | Check remember me, re-open browser | Session restored | ✅ Pass |
| TC_LGN_008 | Logout | Click logout from menu | Redirected to login | ✅ Pass |

> Full test cases for all modules are in the `/test-cases/` folder.

---

## Bug Reports

Sample defect from the bug report log:

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_001 |
| **Summary** | Account not locked after 5 failed login attempts |
| **Module** | Login |
| **Steps to Reproduce** | 1. Enter wrong password 5+ times 2. Observe result |
| **Expected** | Account locked with warning message |
| **Actual** | No lockout occurs — unlimited attempts allowed |
| **Severity** | High |
| **Priority** | High |
| **Status** | Open |
| **Tool** | Mantis |

> Full defect log with all 5 bugs is in `/bug-reports/Bug_Report_Log.md`.

---

## Automation Setup

### Prerequisites

- Java JDK 11+
- Maven
- Chrome + ChromeDriver (matching versions)
- TestNG plugin (IntelliJ or Eclipse)

### Run Tests

```bash
# Clone the repo
git clone https://github.com/dhaval2194/orangehrm-selenium-testing.git
cd orangehrm-selenium-testing

# Run all tests via Maven
mvn test

# Or run via TestNG XML
Right-click testng.xml → Run As → TestNG Suite
```

### Target Application

Tests run against the live OrangeHRM demo:
> https://opensource-demo.orangehrmlive.com/
> Username: `Admin` | Password: `admin123`

---

## Tools Used

| Tool | Purpose |
|------|---------|
| Selenium WebDriver | UI test automation |
| Java | Test scripting language |
| TestNG | Test framework & reporting |
| XPath / CSS Selectors | Element identification |
| Mantis | Defect tracking |
| TestLink | Test case management |
| Chrome WebDriver | Browser execution |
| Maven | Build & dependency management |

---

## Author

**Dhaval Patel**
MSc Computer Science — University of East London, United Kingdom

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Dhaval%20Patel-blue?style=flat-square&logo=linkedin)](https://linkedin.com/in/dhaval-patel-70778a3a9)
[![GitHub](https://img.shields.io/badge/GitHub-dhaval2194-black?style=flat-square&logo=github)](https://github.com/dhaval2194)
[![Email](https://img.shields.io/badge/Email-dhavalkpatel001%40gmail.com-red?style=flat-square&logo=gmail)](mailto:dhavalkpatel001@gmail.com)

---

> *QA Testing Project — Manual & Selenium WebDriver Automation*
