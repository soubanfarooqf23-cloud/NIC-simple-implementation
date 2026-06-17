# NIC System - Quick Start Guide

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup Steps

### 1. Database Setup
```bash
# Login to MySQL
mysql -u root -p

# Create database
CREATE DATABASE nic_db;

# Import schema
USE nic_db;
source /path/to/nic-system/schema.sql
```

### 2. Configure Application
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nic_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
jwt.secret=YOUR_SECRET_KEY_HERE
```

### 3. Build & Run
```bash
cd nic-system
mvn clean install
mvn spring-boot:run
```

### 4. Access Application
Open browser and navigate to:
- **Login:** http://localhost:8080/login.html

## Test the System

### As USER (Apply for NIC)
1. Login with:
   - Username: `user`
   - Password: `user123`
2. Click "Apply for NIC"
3. Upload a picture
4. Fill demographic form
5. Fill address form
6. Click "My Applications" to track

### As APPROVER (Review Applications)
1. Logout and login with:
   - Username: `approver`
   - Password: `approver123`
2. Navigate to: http://localhost:8080/review.html
3. Click "View Details" to see application
4. Click "Approve" or "Reject"
5. Navigate to: http://localhost:8080/nic-generation.html
6. Click "Generate NIC" for approved applications
7. Click "Close Application" to complete

### As ADMIN (Manage Users)
1. Logout and login with:
   - Username: `admin`
   - Password: `admin123`
2. Navigate to: http://localhost:8080/admin.html
3. Create new users
4. Assign roles
5. Enable/disable users

## Available Pages

### Public
- `/login.html` - Login page

### USER Role
- `/dashboard.html` - Main dashboard
- `/upload-picture.html` - Picture upload
- `/demographic.html` - Demographic form
- `/address.html` - Address form
- `/tracking.html` - Track application status

### APPROVER/ADMIN Role
- `/review.html` - Review applications
- `/nic-generation.html` - Generate NIC & close applications

### ADMIN Role
- `/admin.html` - User management

## Troubleshooting

### Database Connection Error
- Verify MySQL is running
- Check credentials in `application.properties`
- Ensure `nic_db` database exists

### Login Failed
- Verify user exists in database
- Check password (default passwords in schema.sql)
- Clear browser localStorage

### Picture Upload Failed
- Check file size (max 16MB for LONGBLOB)
- Verify tracking ID is valid
- Check JWT token is present

### NIC Not Showing
- Verify application status is APPROVED
- Check processing_queue.stage is PRINTING
- Ensure NIC was generated (check person table)

## Development Notes

### Adding New Users Programmatically
```sql
-- Password is BCrypt hash of "password123"
INSERT INTO users (user_name, password, status) 
VALUES ('newuser', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ACTIVE');

-- Assign USER role (role_id=1)
INSERT INTO role_map (role_id, user_id) VALUES (1, LAST_INSERT_ID());
```

### Generating BCrypt Password Hash
Use online BCrypt generator or:
```java
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String hash = encoder.encode("yourpassword");
```

### Checking Application Status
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

### Finding Generated NICs
```sql
SELECT 
    p.generate_num as nic,
    p.first_name,
    p.last_name,
    u.user_name,
    p.generated_at
FROM person p
JOIN users u ON p.user_id = u.user_id;
```

## API Testing with cURL

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"userName":"user","password":"user123"}'
```

### Create Application
```bash
curl -X POST http://localhost:8080/api/applications \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Track Application
```bash
curl http://localhost:8080/api/tracking/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Next Steps
- Customize UI styling
- Add email notifications
- Implement payment gateway for fees
- Add document upload (birth certificate, etc.)
- Generate PDF NIC cards
- Add audit logging
