# Supabase setup and environment configuration

1. Create a free Supabase project
   - Go to https://app.supabase.com and sign up / sign in.
   - Create a new project (enter project name, password, and region).

2. Get your database connection info
   - Open your project and go to Settings → Database → Connection string.
   - Copy the `Connection string (JDBC)` or `Connection string (URI)`.
   - If you copy the URI (postgres://user:pass@host:5432/db), convert to JDBC form:
     `jdbc:postgresql://host:5432/db?user=<user>&password=<pass>&sslmode=require`
     or set `DATABASE_URL` to `jdbc:postgresql://host:5432/db` and set `DATABASE_USER`/`DATABASE_PASSWORD` separately.

3. Set environment variables on Windows (persistent)
   - Open PowerShell as Administrator and run:

```powershell
setx DATABASE_URL "jdbc:postgresql://<HOST>:5432/<DB_NAME>" /M
setx DATABASE_USER "<DB_USER>" /M
setx DATABASE_PASSWORD "<DB_PASSWORD>" /M
setx CLOUDINARY_CLOUD_NAME "<cloud_name>" /M
setx CLOUDINARY_API_KEY "<api_key>" /M
setx CLOUDINARY_API_SECRET "<api_secret>" /M
setx JWT_SECRET "<a_strong_secret>" /M
```

- Close and re-open your terminal (or sign out/in) for `setx` changes to take effect.

4. Temporary session-only env vars (current PowerShell session)

```powershell
$env:DATABASE_URL = 'jdbc:postgresql://<HOST>:5432/<DB_NAME>'
$env:DATABASE_USER = '<DB_USER>'
$env:DATABASE_PASSWORD = '<DB_PASSWORD>'
$env:CLOUDINARY_CLOUD_NAME = '<cloud_name>'
$env:CLOUDINARY_API_KEY = '<api_key>'
$env:CLOUDINARY_API_SECRET = '<api_secret>'
$env:JWT_SECRET = '<a_strong_secret>'
```

5. Restart the backend

```powershell
cd "C:\Users\Admin\Desktop\New folder (3)\job-portal-backend"
mvn spring-boot:run
```

6. Validate
   - GET http://localhost:8080/api/jobs — should return seeded jobs (if seed code runs).
   - H2 fallback: If `DATABASE_URL` not set, the app currently uses an in-memory H2 database and the console is at `/h2-console`.

If you want, paste your Supabase JDBC connection string here (or grant temporary access), and I can update the environment in this session and restart the app for you.
