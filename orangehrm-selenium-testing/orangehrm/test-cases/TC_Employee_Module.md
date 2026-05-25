# Test Cases – Employee Management (PIM) Module

**Module:** Personal Information Management (PIM)  
**Application:** OrangeHRM (https://opensource-demo.orangehrmlive.com/)  
**Prepared by:** Dhaval Patel  
**Test Type:** Functional, Regression  
**Total Test Cases:** 10

---

| TC ID | Test Case Title | Preconditions | Test Steps | Expected Result | Actual Result | Status | Priority |
|-------|----------------|---------------|------------|-----------------|---------------|--------|----------|
| TC_PIM_001 | Add new employee with valid details | Logged in as Admin | 1. Go to PIM > Add Employee 2. Enter First Name, Last Name 3. Click Save | Employee created, appears in list | As expected | ✅ Pass | High |
| TC_PIM_002 | Add employee with duplicate Employee ID | Logged in as Admin | 1. Go to PIM > Add Employee 2. Enter an existing Employee ID 3. Click Save | Error: "Employee Id already exists" | As expected | ✅ Pass | High |
| TC_PIM_003 | Search employee by name | At least one employee exists | 1. Go to PIM > Employee List 2. Enter employee name in search 3. Click Search | Matching employee(s) displayed | As expected | ✅ Pass | High |
| TC_PIM_004 | Search with non-existent name | Logged in as Admin | 1. Go to Employee List 2. Search for "ZZZZNOTEXIST" | "No Records Found" message shown | As expected | ✅ Pass | Medium |
| TC_PIM_005 | Edit employee personal details | Employee record exists | 1. Open employee record 2. Edit first name 3. Click Save | Changes saved and reflected | As expected | ✅ Pass | High |
| TC_PIM_006 | Delete an employee record | Employee record exists | 1. Select employee from list 2. Click Delete 3. Confirm deletion | Employee removed from system | As expected | ✅ Pass | High |
| TC_PIM_007 | Upload profile photo | Employee record open | 1. Click profile picture area 2. Upload valid JPG under 1MB 3. Save | Photo uploaded and displayed | As expected | ✅ Pass | Low |
| TC_PIM_008 | Upload invalid file type as photo | Employee record open | 1. Attempt to upload a .pdf as profile photo | Error: invalid file type | Error not shown — PDF accepted | ❌ Fail | Medium |
| TC_PIM_009 | Add employee with mandatory fields missing | Logged in as Admin | 1. Go to Add Employee 2. Leave First Name blank 3. Click Save | Validation error on First Name | As expected | ✅ Pass | High |
| TC_PIM_010 | View employee list pagination | 10+ employees exist | 1. Go to PIM > Employee List 2. Check records per page and pagination controls | Pagination works correctly | As expected | ✅ Pass | Medium |

---

## Notes

- TC_PIM_008 raised as **BUG_002** in the defect log — file type validation not enforced on photo upload
- Regression tests include: TC_PIM_001, TC_PIM_003, TC_PIM_005, TC_PIM_006
- All tests executed on Chrome (latest) using Windows 11
