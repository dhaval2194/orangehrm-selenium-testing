# Test Cases – Leave Management Module

**Module:** Leave  
**Prepared by:** Dhaval Patel  
**Test Type:** Functional, Regression  
**Total Test Cases:** 8

---

| TC ID | Test Case Title | Test Steps | Expected Result | Status | Priority |
|-------|----------------|------------|-----------------|--------|----------|
| TC_LVE_001 | Apply for leave with valid dates | 1. Go to Leave > Apply 2. Select leave type 3. Enter valid future dates 4. Submit | Leave request submitted successfully | ✅ Pass | High |
| TC_LVE_002 | Apply for leave with past date | 1. Go to Leave > Apply 2. Enter a past date 3. Submit | Error: cannot apply for past dates | ✅ Pass | High |
| TC_LVE_003 | Apply leave with start date after end date | 1. Set start date after end date 2. Submit | Validation error shown | ✅ Pass | High |
| TC_LVE_004 | Cancel a pending leave request | 1. Go to My Leave > pending request 2. Click Cancel | Leave request cancelled | ✅ Pass | Medium |
| TC_LVE_005 | Admin approves leave request | 1. Log in as Admin 2. Go to Leave > Leave List 3. Approve request | Status changes to Approved | ✅ Pass | High |
| TC_LVE_006 | Admin rejects leave request | 1. Log in as Admin 2. Reject a pending leave | Status changes to Rejected | ✅ Pass | High |
| TC_LVE_007 | View leave balance | 1. Go to Leave > My Entitlements | Leave balances displayed per type | ✅ Pass | Medium |
| TC_LVE_008 | Apply leave exceeding balance | 1. Apply for more days than balance | Warning or block shown | No warning shown — overapplication allowed | ❌ Fail | High |

---

# Test Cases – Recruitment Module

**Module:** Recruitment  
**Total Test Cases:** 7

---

| TC ID | Test Case Title | Test Steps | Expected Result | Status | Priority |
|-------|----------------|------------|-----------------|--------|----------|
| TC_REC_001 | Create a new job vacancy | 1. Go to Recruitment > Vacancies 2. Click Add 3. Fill details 4. Save | Vacancy created and listed | ✅ Pass | High |
| TC_REC_002 | Add job applicant to vacancy | 1. Open vacancy 2. Click Add Candidate 3. Fill applicant details 4. Save | Applicant added successfully | ✅ Pass | High |
| TC_REC_003 | Upload CV for applicant | 1. Open applicant record 2. Upload a PDF CV | CV uploaded and accessible | ✅ Pass | Medium |
| TC_REC_004 | Schedule interview for applicant | 1. Open applicant 2. Schedule Interview 3. Set date/time/interviewers | Interview scheduled and visible | ✅ Pass | High |
| TC_REC_005 | Reject applicant | 1. Open applicant 2. Click Reject | Status changes to Rejected | ✅ Pass | Medium |
| TC_REC_006 | Search vacancies by job title | 1. Go to Vacancies 2. Search by title | Matching vacancies shown | ✅ Pass | Medium |
| TC_REC_007 | Create vacancy with missing mandatory fields | 1. Go to Add Vacancy 2. Leave Job Title blank 3. Save | Validation error shown | ✅ Pass | High |

---

# Test Cases – Admin Module

**Module:** Admin – User Management  
**Total Test Cases:** 5

---

| TC ID | Test Case Title | Test Steps | Expected Result | Status | Priority |
|-------|----------------|------------|-----------------|--------|----------|
| TC_ADM_001 | Add new system user | 1. Go to Admin > User Management 2. Add User 3. Fill details 4. Save | User created and listed | ✅ Pass | High |
| TC_ADM_002 | Assign ESS role to user | 1. Create user with ESS role | User has limited access (no admin menus) | ✅ Pass | High |
| TC_ADM_003 | Reset user password | 1. Open user 2. Change password 3. Save | Password updated | ✅ Pass | High |
| TC_ADM_004 | Delete system user | 1. Select user 2. Click Delete 3. Confirm | User removed | ✅ Pass | Medium |
| TC_ADM_005 | Search user by username | 1. Go to User Management 2. Search by username | Matching user shown | ✅ Pass | Medium |
