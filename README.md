# PHPTravels – Software Testing Graduation Project

## About the Project

This repository contains the documentation, test artifacts, and deliverables of our Software Testing Graduation Project as part of the **Digital Egypt Pioneers Initiative (DEPI)**.

The project tests the **PHPTravels Demo Web Application** to evaluate its functionality, identify defects, and verify its main business workflows for the **Customer** and **Admin** roles. It covers the full testing lifecycle: test planning, manual testing, API testing, and web UI automation.

## Application Under Test

| Item | Value |
|---|---|
| Application | PHPTravels Demo (travel booking platform) |
| Frontend website | https://phptravels.net |
| Login page (Customer and Admin) | https://phptravels.net/login |
| Demo request page | https://phptravels.com/demo |
| Application type | Web application |

The demo accounts are the public ones provided by PHPTravels in the demo access email (Customer and Admin accounts).

## Testing Scope

| User Role | In scope | Testing focus |
|---|---|---|
| Customer | ✅ | Login and registration, account and profile, search, flight booking, My Bookings |
| Admin | ✅ | Login, dashboard KPIs and reports, users, bookings and administrative operations |
| Agent | ❌ | Out of scope |
| Supplier | ❌ | Out of scope |

**API testing** was performed on the public **AutomationExercise API** (https://automationexercise.com/api_list) using Postman.

## Testing Approach

### Phase 1: Manual Testing ✅

- Functional, positive and negative testing
- Exploratory testing
- End-to-end testing across both roles
- Boundary value analysis and equivalence partitioning
- Error guessing
- Defect reporting and retesting

Test cases and bug reports are documented in Google Sheets (exported as Excel in this repository).

### Phase 2: API Testing ✅

- Postman collections for **Positive**, **Negative** and **Edge** cases
- Status code, response body and header validation
- Bug reports with evidence checked against the official API documentation

### Phase 3: Web UI Automation ✅

- Selenium WebDriver + TestNG + Maven (Java)
- **Page Object Model**: one class per page, with page methods returning the next page
- End-to-end tests for Customer, Admin, and one cross-role journey (Customer + Admin in the same test)
- Tests grouped into **positive**, **negative** and **edge** suites in `testng.xml`

## Results Summary

### Manual Testing – PHPTravels

| Area | Test cases | Pass | Fail | Blocked | Retest | Duplicate | Not executed |
|---|---|---|---|---|---|---|---|
| Authentication (login, register, reset, roles) | 55 | 49 | 3 | 2 | 1 | 0 | 0 |
| Customer (User Role) | 28 | 3 | 9 | 0 | 0 | 0 | 16 |
| Admin (Admin Role) | 69 | 30 | 14 | 2 | 1 | 2 | 20 |
| **Total** | **152** | **82** | **26** | **4** | **2** | **2** | **36** |

**Pass rate of executed cases:** 75.9% (82 passed of 108 executed)

### Bug Report – PHPTravels

**23 bugs** reported (BUG-01 to BUG-23):

| Severity | Count | Priority | Count | Assigned to | Count |
|---|---|---|---|---|---|
| Critical | 1 | High | 11 | Backend | 15 |
| Major | 12 | Medium | 10 | Frontend | 8 |
| Minor | 10 | Low | 2 | | |

Highlights:

| Bug | Severity | Summary |
|---|---|---|
| BUG-19 | Critical | After a successful payment, the Back button reopens the booking / payment flow |
| BUG-04 / BUG-05 | Major | Admin dashboard Bookings count and Gross value differ from the reports |
| BUG-06 | Major | Admin "Accounts by type" breakdown does not add up to the Users total |
| BUG-11 / BUG-15 | Major | Child age and date of birth stop at 11 years (supported range is 2–17) |
| BUG-13 / BUG-14 | Major | Missing passenger details and an expiring passport are accepted at booking |
| BUG-20 | Minor | Login fails when the email is typed in upper case |

### API Testing – AutomationExercise

| Collection | Test cases | Passed | Failed |
|---|---|---|---|
| Positive | 12 | 10 | 2 |
| Negative | 19 | 0 | 19 |
| Edge cases | 19 | 6 | 13 |
| **Total** | **50** | **16** | **34** |

**34 API bugs** reported (High: 18, Medium: 14, Low: 2). The main root cause (27 bugs): the API always returns **HTTP 200**, and the real result code is only inside the JSON body (`responseCode`). Other findings include stored XSS through the account name, case-sensitive email uniqueness, missing email validation, duplicate brand records, and JSON served as `text/html`.

### Web UI Automation – PHPTravels

| Test class | Test | Suite | Covers |
|---|---|---|---|
| `CustomerE2ETests` | `customerLogin_viewProfileAndBookings`: login → profile email → My Bookings → logout | positive | TC-AUTH-01, 19, TC-USR-12, 13 |
| `CustomerE2ETests` | `customer_cannotOpenAdminPages`: admin URL is blocked; after logout the dashboard redirects to login | negative | TC-AUTH-52, 18 |
| `CustomerE2ETests` | `customerLogin_emailWithSpaces`: login with spaces around the email | edge | TC-AUTH-07 |
| `AdminE2ETests` | `adminLogin_findsCustomerInUsers`: admin finds the demo customer with role Customer | positive | TC-AUTH-49, TC-ADM-06 |
| `AdminE2ETests` | `adminLogin_wrongPassword_thenAdminPageBlocked`: error message; admin URL needs login | negative | TC-AUTH-50, 53 |
| `AdminE2ETests` | `adminUsersSearch_unusualInput_findsCustomer`: search in upper case, with spaces, and partial (3 runs, DataProvider) | edge | TC-ADM-06 |
| `AdminCustomerE2ETests` | `customerAccount_isVisibleToAdmin`: the customer's profile email is found by the admin | positive | TC-USR-12, TC-ADM-06 |

**Status:** all automated tests pass (last run: 6 Dec 2026, Microsoft Edge).

## How to Run the Automation Tests

**Prerequisites:** JDK 17, Maven, IntelliJ IDEA, Microsoft Edge (the driver is downloaded automatically by Selenium Manager).

1. Clone the repository:
   ```bash
   git clone https://github.com/Safynazibrahim/DEPI-GIZ5_SWD6_G1-Team2.git
   ```
2. In IntelliJ IDEA, open the repository and let Maven load `Web-Automation/pom.xml`.
3. Right-click `Web-Automation/testng.xml` → **Run**. The suites run in this order:
   1. **Positive Tests**
   2. **Negative Tests**
   3. **Edge Tests**

Notes:
- The admin negative test uses one of the admin account's 5 login attempts (5 wrong attempts lock the shared demo account for 30 minutes). Do not run it many times in a row.
- The demo environment is shared with other users, so its data (bookings, users) can change between runs. The tests check rules, not fixed numbers.

## Repository Structure

```text
DEPI-GIZ5_SWD6_G1-Team2/
│
├── README.md
│
├── Test-Planning/
│   └── PHPtravels-Test Plan.pdf
│
├── Manual Testing/
│   ├── Depi-Grad-TestCases.xlsx          (Summary, Auth, User Role, Admin Role)
│   └── Depi-Grad-BugReport.xlsx          (BUG-01 to BUG-23)
│
├── API Testing/
│   ├── AutomationExercise_1_Positive.postman_collection.json
│   ├── AutomationExercise_2_Negative.postman_collection.json
│   ├── AutomationExercise_3_Edge_Cases.postman_collection.json
│   ├── AutomationExercise_API_Test_Cases.xlsx
│   └── AutomationExercise_API_Bug_Reports.xlsx
│
└── Web-Automation/
    ├── pom.xml
    ├── testng.xml                         (positive → negative → edge suites)
    └── src/test/java/
        ├── base/BaseTest.java             (browser setup / teardown, demo popup)
        ├── data/TestData.java             (URLs and demo accounts)
        ├── shared/DemoPopup.java           (closes the demo notice popup)
        ├── pages/
        │   ├── LoginPage.java
        │   ├── LoggedInBasePage.java      (shared header user menu)
        │   ├── CustomerDashboardPage.java
        │   ├── ProfilePage.java
        │   ├── MyBookingsPage.java
        │   ├── AdminDashboardPage.java
        │   └── AdminUsersPage.java
        └── tests/
            ├── CustomerE2ETests.java
            ├── AdminE2ETests.java
            └── AdminCustomerE2ETests.java
```

## Tools & Technologies

| Tool | Purpose |
|---|---|
| Google Sheets / Excel | Test cases, bug reports and execution tracking |
| Postman | API testing (positive, negative and edge collections) |
| Java 17 | Automation language |
| Selenium WebDriver 4.43 | Browser automation |
| TestNG 7.11 | Test framework, groups, DataProvider, suites |
| Maven | Build and dependency management |
| IntelliJ IDEA | IDE |
| Microsoft Edge | Browser for automated runs |
| GitHub | Version control and project documentation |

## Team Members

This project is conducted by a team of five DEPI trainees.

| Team Member | Responsibility |
|---|---|
| Member 1 | To be added |
| Member 2 | To be added |
| Member 3 | To be added |
| Member 4 | To be added |
| Member 5 | To be added |

## Project Timeline

1. ✅ **Test Planning:** objectives, scope, testing approach and responsibilities
2. ✅ **Application Exploration:** available functionalities and user roles
3. ✅ **Test Design:** test scenarios and detailed test cases
4. ✅ **Test Execution:** manual test cases executed and results recorded
5. ✅ **Defect Management:** defects reported and tracked
6. ✅ **API Testing:** Postman collections, results and API bug reports
7. ✅ **Automation Phase:** Selenium + TestNG end-to-end tests
8. ⏳ **Final Reporting:** final test summary report

## Project Status

**Current phase:** Final reporting. Manual testing, API testing and web automation are complete.

## Known Limitations

- The demo environment does not send emails, so email verification after registration could not be completed (TC-AUTH-48: Blocked).
- Registration has an anti-bot Security Check, so successful registration is tested manually only.
- Payments and data-changing admin actions were not automated, to avoid changing shared demo data.

---

## Disclaimer

This project is conducted for educational and training purposes as part of the DEPI graduation project.

All testing activities are performed against the provided PHPTravels Demo environment and the public AutomationExercise API. Testing results and identified issues reflect the behavior observed in those environments during the testing period.
