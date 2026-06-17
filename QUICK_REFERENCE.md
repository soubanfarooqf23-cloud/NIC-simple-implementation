# 🎯 NIC System - Quick Reference Card

## 🚀 Quick Start (3 Commands)
```bash
# 1. Setup database
mysql -u root -p < schema.sql

# 2. Configure (edit application.properties)
# Update: username, password, jwt.secret

# 3. Run
./run.sh
```

## 🌐 URLs
| Page | URL | Role |
|------|-----|------|
| Login | http://localhost:8080/login.html | All |
| Dashboard | http://localhost:8080/dashboard.html | USER |
| Tracking | http://localhost:8080/tracking.html | USER |
| Review | http://localhost:8080/review.html | APPROVER |
| NIC Gen | http://localhost:8080/nic-generation.html | APPROVER |
| Admin | http://localhost:8080/admin.html | ADMIN |

## 👥 Default Users
| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| approver | approver123 | APPROVER |
| user | user123 | USER |

## 📋 Workflow Steps
1. **USER**: Login → Apply → Upload Picture → Demographics → Address
2. **APPROVER**: Login → Review → Approve → Generate NIC → Close
3. **ADMIN**: Login → Manage Users → Assign Roles

## 🗄️ Database
```sql
-- Create database
CREATE DATABASE nic_db;

-- Import schema
USE nic_db;
source schema.sql;

-- Check applications
SELECT a.tracking_id, a.status, q.stage, u.user_name
FROM application_info a
JOIN processing_queue q ON a.tracking_id = q.tracking_id
JOIN users u ON a.user_id = u.user_id;

-- Check NICs
SELECT generate_num, first_name, last_name
FROM person;
```

## 🔧 Common Commands
```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Test API
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"userName":"user","password":"user123"}'
```

## 📊 Status Values
| Table | Field | Values |
|-------|-------|--------|
| application_info | status | PENDING, PROCESSING, APPROVED, REJECTED |
| processing_queue | status | IN_QUEUE, PROCESSING, VERIFICATION, PRINTING, CLOSURE |
| processing_queue | stage | SUBMITTED, PICTURE_SUBMITTED, DEMOGRAPHIC_SUBMITTED, ADDRESS_SUBMITTED, REVIEWED, PRINTING, CLOSURE |

## 🐛 Troubleshooting
| Issue | Solution |
|-------|----------|
| Build fails | Check Java 17+, run `mvn clean install -U` |
| DB connection error | Verify MySQL running, check credentials |
| Login fails | Check user exists, clear localStorage |
| NIC not showing | Verify status=APPROVED and stage=PRINTING |

## 📚 Documentation
- **SUMMARY.md** - Start here!
- **QUICKSTART.md** - Setup guide
- **WORKFLOW.md** - Detailed workflow
- **TESTING_CHECKLIST.md** - Test scenarios

## 🎯 Test Workflow
1. Login as `user` / `user123`
2. Click "Apply for NIC"
3. Upload picture
4. Fill demographics
5. Fill address
6. Logout, login as `approver` / `approver123`
7. Go to review.html
8. Approve application
9. Go to nic-generation.html
10. Generate NIC
11. Logout, login as `user`
12. Track application - see NIC!

## 📞 Quick Help
- Port: 8080
- Java: 17+
- MySQL: 8.0+
- Maven: 3.6+

## ✅ Verification Checklist
- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] MySQL running
- [ ] Database created
- [ ] Schema imported
- [ ] application.properties configured
- [ ] Build successful
- [ ] Application running
- [ ] Can login
- [ ] Can create application

---
**Version:** 1.0.0 | **Status:** Production Ready | **Date:** 2026-02-26
