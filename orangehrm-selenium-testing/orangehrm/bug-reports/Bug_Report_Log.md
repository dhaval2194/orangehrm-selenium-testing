# Bug Report Log – OrangeHRM Testing

**Project:** OrangeHRM Web Application Testing  
**Prepared by:** Dhaval Patel  
**Tool Used:** Mantis Bug Tracker  
**Total Defects:** 5

---

## BUG_001 – Account Not Locked After Multiple Failed Login Attempts

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_001 |
| **Related TC** | TC_LGN_006 |
| **Module** | Login & Authentication |
| **Summary** | Account is not locked after 5 consecutive failed login attempts |
| **Steps to Reproduce** | 1. Open login page 2. Enter correct username with wrong password 3. Repeat 5+ times |
| **Expected Result** | Account locked after 5 failed attempts with a lockout message |
| **Actual Result** | No lockout occurs — user can attempt unlimited logins |
| **Severity** | High |
| **Priority** | High |
| **Status** | Open |
| **Environment** | Chrome 124, Windows 11 |
| **Notes** | Security risk — no brute force protection |

---

## BUG_002 – Invalid File Type Accepted for Employee Profile Photo

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_002 |
| **Related TC** | TC_PIM_008 |
| **Module** | Employee Management (PIM) |
| **Summary** | System accepts PDF files when uploading a profile photo |
| **Steps to Reproduce** | 1. Go to PIM > Employee List 2. Open any employee 3. Click profile photo area 4. Upload a .pdf file |
| **Expected Result** | Error message: "Invalid file type. Please upload JPG or PNG" |
| **Actual Result** | PDF file accepted without validation error |
| **Severity** | Medium |
| **Priority** | Medium |
| **Status** | Open |
| **Environment** | Chrome 124, Windows 11 |
| **Notes** | Could cause display issues; file type validation not enforced |

---

## BUG_003 – Leave Overapplication Not Blocked or Warned

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_003 |
| **Related TC** | TC_LVE_008 |
| **Module** | Leave Management |
| **Summary** | Employees can apply for more leave days than their available balance with no warning |
| **Steps to Reproduce** | 1. Note available leave balance (e.g. 5 days) 2. Apply for leave exceeding balance (e.g. 10 days) 3. Submit request |
| **Expected Result** | Warning shown: "Insufficient leave balance" or request blocked |
| **Actual Result** | Leave application submitted successfully despite exceeding balance |
| **Severity** | High |
| **Priority** | High |
| **Status** | Open |
| **Environment** | Chrome 124, Windows 11 |
| **Notes** | Could result in payroll and HR compliance issues |

---

## BUG_004 – Employee Search Returns No Results for Partial Name

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_004 |
| **Related TC** | TC_PIM_003 |
| **Module** | Employee Management (PIM) |
| **Summary** | Searching by partial first name returns no results in certain cases |
| **Steps to Reproduce** | 1. Go to PIM > Employee List 2. Type first 2 letters of an employee name 3. Click Search |
| **Expected Result** | Employees matching the partial name are returned |
| **Actual Result** | "No Records Found" shown despite matching employees existing |
| **Severity** | Medium |
| **Priority** | Medium |
| **Status** | In Review |
| **Environment** | Chrome 124, Windows 11 |
| **Notes** | Inconsistent — some partial searches work, others do not |

---

## BUG_005 – Vacancy Form Allows Save Without Job Title

| Field | Details |
|-------|---------|
| **Bug ID** | BUG_005 |
| **Related TC** | TC_REC_007 |
| **Module** | Recruitment |
| **Summary** | A job vacancy can be saved without entering a Job Title in some edge cases |
| **Steps to Reproduce** | 1. Go to Recruitment > Vacancies > Add 2. Fill in all fields except Job Title 3. Click Save rapidly twice |
| **Expected Result** | Validation error: "Job Title is required" |
| **Actual Result** | Vacancy saved with blank job title on double-click |
| **Severity** | Low |
| **Priority** | Low |
| **Status** | Open |
| **Environment** | Chrome 124, Windows 11 |
| **Notes** | Race condition on double-click bypasses client-side validation |

---

## Defect Summary

| Bug ID | Module | Severity | Priority | Status |
|--------|--------|----------|----------|--------|
| BUG_001 | Login | High | High | Open |
| BUG_002 | PIM | Medium | Medium | Open |
| BUG_003 | Leave | High | High | Open |
| BUG_004 | PIM | Medium | Medium | In Review |
| BUG_005 | Recruitment | Low | Low | Open |
