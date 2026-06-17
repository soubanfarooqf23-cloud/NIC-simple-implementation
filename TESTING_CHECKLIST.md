# NIC System - Testing Checklist

## Pre-Testing Setup
- [ ] MySQL server is running
- [ ] Database `nic_db` created
- [ ] `schema.sql` imported successfully
- [ ] `application.properties` configured with correct credentials
- [ ] Application built successfully (`mvn clean install`)
- [ ] Application running (`mvn spring-boot:run`)

## Test 1: Authentication
### Login as USER
- [ ] Navigate to http://localhost:8080/login.html
- [ ] Enter username: `user`, password: `user123`
- [ ] Click Login
- [ ] Verify redirect to dashboard
- [ ] Verify "Welcome, user" message displayed

### Login as APPROVER
- [ ] Logout
- [ ] Login with username: `approver`, password: `approver123`
- [ ] Verify successful login

### Login as ADMIN
- [ ] Logout
- [ ] Login with username: `admin`, password: `admin123`
- [ ] Verify successful login

## Test 2: Create Application (USER)
- [ ] Login as `user`
- [ ] Click "Apply for NIC" button
- [ ] Verify alert shows tracking ID
- [ ] Verify redirect to upload-picture.html
- [ ] Note the tracking ID: __________

## Test 3: Upload Picture (USER)
- [ ] Select an image file (JPG/PNG)
- [ ] Click Upload button
- [ ] Verify success alert
- [ ] Verify redirect to demographic.html

## Test 4: Submit Demographics (USER)
- [ ] Fill in the form:
  - First Name: John
  - Last Name: Doe
  - Date of Birth: 1990-01-01
  - Gender: MALE
  - Mother Name: Jane Doe
  - Father Name: James Doe
- [ ] Click Submit
- [ ] Verify success alert
- [ ] Verify redirect to address.html

## Test 5: Submit Address (USER)
- [ ] Fill in the form:
  - House Number: 123
  - Street: Main Street
  - City: Karachi
  - Province: Sindh
  - Country: Pakistan
  - Postal Code: 75500
- [ ] Click Submit
- [ ] Verify success alert

## Test 6: Track Application (USER)
- [ ] Go to dashboard
- [ ] Click "My Applications"
- [ ] Verify application is listed
- [ ] Click "Track" button
- [ ] Verify tracking page shows:
  - Tracking ID
  - Status: PROCESSING
  - Stage: ADDRESS_SUBMITTED
  - Created timestamp
- [ ] Verify NIC number is NOT shown yet

## Test 7: Review Application (APPROVER)
- [ ] Logout and login as `approver`
- [ ] Navigate to http://localhost:8080/review.html
- [ ] Click "Refresh Queue"
- [ ] Verify application appears in queue
- [ ] Click "View Details"
- [ ] Verify details shown:
  - [ ] Picture is displayed
  - [ ] Demographic information is correct
  - [ ] Address information is correct

## Test 8: Approve Application (APPROVER)
- [ ] Click "Approve" button
- [ ] Confirm approval
- [ ] Verify success alert
- [ ] Verify application status updated

## Test 9: Generate NIC (APPROVER)
- [ ] Navigate to http://localhost:8080/nic-generation.html
- [ ] Verify approved application is listed
- [ ] Click "Generate NIC"
- [ ] Confirm generation
- [ ] Verify alert shows 11-digit NIC number
- [ ] Note the NIC: __________

## Test 10: View NIC (USER)
- [ ] Logout and login as `user`
- [ ] Go to dashboard
- [ ] Click "My Applications"
- [ ] Click "Track" on the application
- [ ] Verify NIC number is now displayed
- [ ] Verify it matches the generated NIC

## Test 11: Close Application (APPROVER)
- [ ] Logout and login as `approver`
- [ ] Navigate to http://localhost:8080/nic-generation.html
- [ ] Click "Close Application"
- [ ] Confirm closure
- [ ] Verify success alert

## Test 12: Verify Closure (USER)
- [ ] Logout and login as `user`
- [ ] Track the application
- [ ] Verify stage shows: CLOSURE

## Test 13: Duplicate Prevention
- [ ] Login as `user`
- [ ] Create new application
- [ ] Upload picture
- [ ] Submit SAME demographic data as Test 4
- [ ] Verify error: "Record already present"

## Test 14: Reject Application
- [ ] Create new application with different demographics
- [ ] Complete picture, demographic, and address
- [ ] Login as `approver`
- [ ] Go to review page
- [ ] Click "Reject" on the new application
- [ ] Verify status changes to REJECTED

## Test 15: Admin Functions (ADMIN)
- [ ] Login as `admin`
- [ ] Navigate to http://localhost:8080/admin.html

### Create User
- [ ] Click "Create User"
- [ ] Enter username: `testuser`
- [ ] Enter password: `test123`
- [ ] Click Submit
- [ ] Verify success message

### Assign Role
- [ ] Find the new user in the list
- [ ] Select role: USER
- [ ] Click "Assign Role"
- [ ] Verify success message

### Disable User
- [ ] Click "Disable" on testuser
- [ ] Verify status changes to INACTIVE

### Test Disabled User
- [ ] Logout
- [ ] Try to login as `testuser` with password `test123`
- [ ] Verify login fails or access is denied

## Test 16: API Endpoints (Optional - using cURL)

### Get Current User
```bash
TOKEN="your_jwt_token_here"
curl http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer $TOKEN"
```
- [ ] Verify user details returned

### Get Priorities
```bash
curl http://localhost:8080/api/priorities \
  -H "Authorization: Bearer $TOKEN"
```
- [ ] Verify priorities list returned

### Get Application Status
```bash
curl http://localhost:8080/api/tracking/1/status \
  -H "Authorization: Bearer $TOKEN"
```
- [ ] Verify status and stage returned

## Test 17: Database Verification

### Check Application Flow
```sql
SELECT 
    a.tracking_id,
    a.status,
    q.stage,
    q.status as queue_status,
    u.user_name
FROM application_info a
JOIN processing_queue q ON a.tracking_id = q.tracking_id
JOIN users u ON a.user_id = u.user_id;
```
- [ ] Verify data matches UI

### Check Generated NIC
```sql
SELECT 
    p.generate_num,
    p.first_name,
    p.last_name,
    u.user_name
FROM person p
JOIN users u ON p.user_id = u.user_id;
```
- [ ] Verify NIC is 11 digits
- [ ] Verify demographic data matches

## Test 18: Security Tests

### Unauthorized Access
- [ ] Logout
- [ ] Try to access http://localhost:8080/dashboard.html
- [ ] Verify redirect to login page

### Role-Based Access
- [ ] Login as `user`
- [ ] Try to access http://localhost:8080/admin.html
- [ ] Verify access denied or no admin functions visible

## Test 19: Edge Cases

### Empty Form Submission
- [ ] Try to submit demographic form with empty fields
- [ ] Verify validation errors

### Invalid File Upload
- [ ] Try to upload non-image file
- [ ] Verify error handling

### Invalid Tracking ID
- [ ] Try to access tracking page with invalid ID
- [ ] Verify error handling

## Test 20: Complete Workflow (End-to-End)
- [ ] Create application as USER
- [ ] Upload picture
- [ ] Submit demographics
- [ ] Submit address
- [ ] Review as APPROVER
- [ ] Approve application
- [ ] Generate NIC
- [ ] Verify NIC visible to USER
- [ ] Close application
- [ ] Verify final status

## Summary
- Total Tests: 20
- Passed: ____
- Failed: ____
- Notes: _______________________________________________

## Issues Found
1. _______________________________________________
2. _______________________________________________
3. _______________________________________________

## Test Environment
- Date: _______________
- Tester: _______________
- Java Version: _______________
- MySQL Version: _______________
- Browser: _______________
