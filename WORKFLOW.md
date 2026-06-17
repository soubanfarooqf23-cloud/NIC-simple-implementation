# NIC System - Complete Workflow Documentation

## System Overview
The NIC System manages National Identity Card applications through a multi-stage workflow with role-based access control.

## User Roles
1. **USER** - Can apply for NIC and track applications
2. **APPROVER** - Can review and approve/reject applications
3. **ADMIN** - Can manage users and perform all operations

## Complete Application Workflow

### Stage 1: Authentication & Login
**URL:** `/login.html`
- User enters credentials
- System validates against `users` table
- JWT token generated and stored
- User redirected based on role

### Stage 2: Create Application (USER)
**URL:** `/dashboard.html`
- USER clicks "Apply for NIC"
- System creates record in `application_info`:
  - `status = PENDING`
  - `tracking_id` generated
- System creates record in `processing_queue`:
  - `status = IN_QUEUE`
  - `stage = SUBMITTED`
- User redirected to picture upload

### Stage 3: Picture Upload (USER)
**URL:** `/upload-picture.html?trackingId={id}`
- USER uploads photo
- System saves to `picture` table
- Updates `application_info.status = PROCESSING`
- Updates `processing_queue`:
  - `status = PROCESSING`
  - `stage = PICTURE_SUBMITTED`
- User redirected to demographic form

### Stage 4: Demographic Submission (USER)
**URL:** `/demographic.html?trackingId={id}`
- USER fills demographic information
- System checks for duplicates in `demographic` table
- If duplicate found: Error "Record already present"
- If unique: Save to `demographic` table
- Updates `processing_queue.stage = DEMOGRAPHIC_SUBMITTED`
- User redirected to address form

### Stage 5: Address Submission (USER)
**URL:** `/address.html?trackingId={id}`
- USER fills address information
- System saves to `address` table
- Updates `processing_queue.stage = ADDRESS_SUBMITTED`
- Application ready for review

### Stage 6: Track Application (USER)
**URL:** `/tracking.html?trackingId={id}`
- USER can view:
  - Current status
  - Current stage
  - NIC number (if PRINTING or APPROVED)

### Stage 7: Review Application (APPROVER/ADMIN)
**URL:** `/review.html`
- APPROVER views queue of PROCESSING applications
- Can view full details:
  - Picture
  - Demographic data
  - Address
- Actions:
  - **Approve**: Sets `application_info.status = APPROVED`, `stage = REVIEWED`
  - **Reject**: Sets `application_info.status = REJECTED`, `stage = REJECTED`

### Stage 8: Generate NIC (APPROVER/ADMIN)
**URL:** `/nic-generation.html`
- APPROVER views APPROVED applications
- Clicks "Generate NIC"
- System:
  - Creates unique 11-digit NIC
  - Saves to `person` table with demographic data
  - Updates `processing_queue`:
    - `status = PRINTING`
    - `stage = PRINTING`
- NIC now visible to USER

### Stage 9: Close Application (APPROVER/ADMIN)
**URL:** `/nic-generation.html`
- APPROVER clicks "Close Application"
- System updates `processing_queue`:
  - `status = CLOSURE`
  - `stage = CLOSURE`
- Application lifecycle complete

### Stage 10: Admin Functions (ADMIN)
**URL:** `/admin.html`
- Create new users
- Assign/remove roles
- Enable/disable users
- View all users

## Database Tables & Relationships

### Core Tables
- `users` - User accounts
- `roles` - Role definitions (USER, APPROVER, ADMIN)
- `role_map` - User-role assignments
- `priority` - Application priorities
- `application_info` - Main application records
- `processing_queue` - Workflow stages
- `picture` - Applicant photos
- `demographic` - Personal information
- `address` - Address information
- `person` - Generated NIC records
- `fee` - Fee information

## API Endpoints Summary

### Authentication
- `POST /api/auth/login` - Login
- `POST /api/auth/logout` - Logout
- `GET /api/auth/me` - Current user info

### Applications (USER)
- `POST /api/applications` - Create application
- `GET /api/applications/my` - Get user's applications
- `GET /api/applications/{trackingId}` - Get application details
- `POST /api/applications/{trackingId}/picture` - Upload picture
- `GET /api/applications/{trackingId}/picture` - Get picture
- `POST /api/applications/{trackingId}/demographic` - Submit demographic
- `GET /api/applications/{trackingId}/demographic` - Get demographic
- `POST /api/applications/{trackingId}/address` - Submit address
- `GET /api/applications/{trackingId}/address` - Get address

### Tracking (USER)
- `GET /api/tracking/{trackingId}` - Full tracking info
- `GET /api/tracking/{trackingId}/status` - Status only

### Review (APPROVER/ADMIN)
- `GET /api/review/queue` - Get application queue
- `GET /api/review/{trackingId}` - Get full application details
- `POST /api/review/{trackingId}/approve` - Approve application
- `POST /api/review/{trackingId}/reject` - Reject application

### NIC Generation (APPROVER/ADMIN)
- `POST /api/nic/{trackingId}/generate` - Generate NIC
- `POST /api/nic/{trackingId}/close` - Close application

### Admin (ADMIN)
- `POST /api/admin/users` - Create user
- `GET /api/admin/users` - List all users
- `GET /api/admin/users/{userId}` - Get user details
- `PUT /api/admin/users/{userId}/status` - Update user status
- `POST /api/admin/users/{userId}/roles` - Assign role
- `DELETE /api/admin/users/{userId}/roles/{roleId}` - Remove role

### Priorities
- `GET /api/priorities` - Get all priorities

## Status & Stage Values

### Application Status (application_info.status)
- `PENDING` - Initial state
- `PROCESSING` - Picture uploaded, in progress
- `APPROVED` - Approved by reviewer
- `REJECTED` - Rejected by reviewer

### Queue Status (processing_queue.status)
- `IN_QUEUE` - Waiting to be processed
- `PROCESSING` - Being processed by user
- `VERIFICATION` - Under review
- `PRINTING` - NIC generated
- `CLOSURE` - Application closed

### Stage Values (processing_queue.stage)
- `SUBMITTED` - Initial submission
- `PICTURE_SUBMITTED` - Picture uploaded
- `DEMOGRAPHIC_SUBMITTED` - Demographics filled
- `ADDRESS_SUBMITTED` - Address filled
- `REVIEWED` - Approved/rejected by reviewer
- `REJECTED` - Application rejected
- `PRINTING` - NIC generated
- `CLOSURE` - Application closed

## Default Credentials

### Admin
- Username: `admin`
- Password: `admin123`
- Role: ADMIN

### Approver
- Username: `approver`
- Password: `approver123`
- Role: APPROVER

### User
- Username: `user`
- Password: `user123`
- Role: USER

## Security
- JWT-based authentication
- Role-based access control
- Password encryption using BCrypt
- Token stored in localStorage
- All API calls require Authorization header

## Duplicate Prevention
The system prevents duplicate NIC applications by checking:
- First name
- Last name
- Date of birth
- Mother's name
- Father's name

If all five fields match an existing record, the application is rejected.
