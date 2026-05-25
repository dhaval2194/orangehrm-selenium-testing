# Test Cases – Login Module

**Module:** Login & Authentication  
**Application:** OrangeHRM (https://opensource-demo.orangehrmlive.com/)  
**Prepared by:** Dhaval Patel  
**Test Type:** Functional, Negative, Security  
**Total Test Cases:** 8

---

| TC ID | Test Case Title | Preconditions | Test Steps | Expected Result | Actual Result | Status | Priority |
|-------|----------------|---------------|------------|-----------------|---------------|--------|----------|
| TC_LGN_001 | Valid login with correct credentials | App is open on login page | 1. Enter username: Admin 2. Enter password: admin123 3. Click Login | User is redirected to Dashboard | As expected | ✅ Pass | High |
| TC_LGN_002 | Login with incorrect password | App is open on login page | 1. Enter username: Admin 2. Enter wrong password 3. Click Login | Error message: "Invalid credentials" | As expected | ✅ Pass | High |
| TC_LGN_003 | Login with empty username | App is open on login page | 1. Leave username blank 2. Enter password 3. Click Login | Validation error: "Required" shown below username | As expected | ✅ Pass | High |
| TC_LGN_004 | Login with empty password | App is open on login page | 1. Enter username 2. Leave password blank 3. Click Login | Validation error: "Required" shown below password | As expected | ✅ Pass | High |
| TC_LGN_005 | Login with both fields empty | App is open on login page | 1. Leave both fields blank 2. Click Login | Validation errors shown on both fields | As expected | ✅ Pass | Medium |
| TC_LGN_006 | Account lockout after multiple failed attempts | App is open on login page | 1. Enter wrong password 5 times in a row | Account locked message displayed | No lockout — unlimited attempts allowed | ❌ Fail | High |
| TC_LGN_007 | SQL injection in username field | App is open on login page | 1. Enter `' OR '1'='1` in username 2. Enter any password 3. Click Login | Login rejected, no SQL error exposed | As expected | ✅ Pass | High |
| TC_LGN_008 | Successful logout | User is logged in | 1. Click on user avatar top-right 2. Click Logout | User redirected to login page, session cleared | As expected | ✅ Pass | Medium |

---

## Notes

- TC_LGN_006 raised as **BUG_001** in the defect log — account lockout feature not functioning
- All tests executed on Chrome (latest) using Windows 11
- TC_LGN_001 and TC_LGN_008 are included in the Smoke Test suite
