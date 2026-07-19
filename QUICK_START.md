# TalentBridge - Quick Start Guide

## Prerequisites
- Java 21 (already installed in your system)
- Node.js & npm
- Maven (available in your system)

---

## Running the Backend (Java)

### Option 1: Using Maven (Recommended)

```powershell
cd "c:\Users\Admin\Desktop\✅Job Portal ✅\job-portal-backend"

# Build and run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Option 2: Using JAR file

```powershell
cd "c:\Users\Admin\Desktop\✅Job Portal ✅\job-portal-backend"

# Build the JAR
mvn clean package

# Run the JAR
java -jar target/job-portal-backend-0.0.1-SNAPSHOT.jar
```

---

## Running the Frontend (Angular)

### Step 1: Open a new terminal and navigate to frontend

```powershell
cd "c:\Users\Admin\Desktop\✅Job Portal ✅\talentbridge-frontend"
```

### Step 2: Start the development server

```powershell
npm start
```

or if that doesn't work:

```powershell
ng serve --open
```

The frontend will start on `http://localhost:4200`

---

## Testing Registration

### URL
Navigate to: `http://localhost:4200/register`

### Steps
1. Enter Full Name (e.g., "John Doe")
2. Enter Email (e.g., "john@example.com")
3. Enter Password (e.g., "password123")
4. Click "Register" button

### Expected Behavior
- ✅ If successful: You'll be redirected to login page
- ❌ If failed: You'll see an error message explaining what went wrong

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| "Cannot GET /register" | Frontend is not running. Start with `npm start` or `ng serve` |
| "Cannot connect to backend" | Backend is not running. Start with `mvn spring-boot:run` |
| "Email already registered" | That email is already in the database. Try a different email |
| "All fields are required" | Make sure to fill in Full Name, Email, and Password |
| "Registration failed" | Check browser console (F12 > Console) for detailed error |

---

## Debugging

### View Backend Logs
- The backend logs SQL queries and errors to the console
- Look for error messages starting with `[ERROR]`

### View Frontend Errors
1. Open Developer Tools: `F12` in browser
2. Go to "Console" tab
3. Try to register and watch for error messages

### Check Database (H2 Console)
Navigate to: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:talentbridge`
- Username: `sa`
- Password: (leave empty)
- Click "Connect"

### View Registered Users
```sql
SELECT * FROM users;
```

---

## Troubleshooting Commands

```powershell
# Check if port 8080 is in use
netstat -ano | findstr :8080

# Kill process on port 8080 (if needed)
taskkill /PID <PID> /F

# Check if npm packages are installed
npm list

# Reinstall npm packages if needed
rm -r node_modules package-lock.json
npm install
```

---

## Important Notes

✅ **Java 21 Upgrade**: Backend now runs on Java 21 LTS with Spring Boot 3.4.0

✨ **New Features in This Build**:
- Better error messages in registration
- Email validation (duplicate email detection)
- Improved form validation on frontend
- Error display in UI instead of alert boxes

🔒 **Security Improvements**:
- Fixed 2 HIGH-severity CVEs in PostgreSQL driver
- Password validation with bcrypt
- CORS properly configured

---

## Next Steps

1. ✅ Start Backend: `mvn spring-boot:run`
2. ✅ Start Frontend: `npm start` (in new terminal)
3. ✅ Test Registration: Go to `http://localhost:4200/register`
4. ✅ Try Login: Go to `http://localhost:4200/login`

---

**For more help, check the console logs and browser developer tools (F12)**
