# Fabricate Deployment & Production Configuration Guide

This guide covers deploying the **Fabricate Frontend** on **Vercel** and connecting it with the **Fabricate Backend** (Spring Boot executable JAR / Maven).

---

## 1. Deploying Frontend to Vercel

### Step 1: Vercel Project Setup
1. Log in to [Vercel](https://vercel.com).
2. Click **Add New...** -> **Project**.
3. Select your `Fabricate-Frontend` repository.
4. Vercel will automatically detect **Vite** as the framework preset.
   - **Build Command**: `npm run build`
   - **Output Directory**: `dist`

### Step 2: Set Environment Variables on Vercel
In Vercel -> **Project Settings** -> **Environment Variables**, add:

| Variable Name | Example Value | Description |
| :--- | :--- | :--- |
| `VITE_API_URL` | `https://your-backend-host.com` | Base URL of your deployed backend (no trailing slash) |

> 📌 **Note:** Whenever you change `VITE_API_URL`, trigger a new deployment in Vercel to bake the new variable into the Vite production bundle.

### Step 3: SPA Client-Side Routing
The frontend repository already contains `vercel.json` with single-page routing rewrites:
```json
{
  "rewrites": [
    { "source": "/(.*)", "destination": "/index.html" }
  ]
}
```

---

## 2. Deploying Backend (Spring Boot Executable JAR)

You can host the Spring Boot JAR backend on cloud platforms like **Render** (Web Service), **Railway**, **AWS Elastic Beanstalk**, **Heroku**, or any VPS.

### Standard Build & Run Commands
- **Build Command**: `./mvnw clean package -DskipTests`
- **Start Command**: `java -jar target/Fabricate-0.0.1-SNAPSHOT.jar` (or `java -jar target/*.jar`)

### Required Environment Variables on Backend Host

| Environment Variable | Description / Example |
| :--- | :--- |
| `PORT` | Set automatically by host (defaults to `8080`) |
| `CORS_ALLOWED_ORIGINS` | `https://your-frontend.vercel.app` (Comma-separated allowed origins) |
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://<neon-db-host>/neondb?sslmode=require` |
| `SPRING_DATASOURCE_USERNAME` | Database username |
| `SPRING_DATASOURCE_PASSWORD` | Database password |
| `JWT_SECRET` | Base64-encoded secret key |

---

## 3. Verification Checklist

1. **Frontend to Backend Connection**:
   - Open browser Developer Tools (`Network` tab).
   - Verify request URLs point to `VITE_API_URL` (e.g. `https://your-backend-host.com/api/auth/login`).
2. **CORS Check**:
   - Pre-flight `OPTIONS` requests should respond with `200 OK` and `Access-Control-Allow-Origin` matching your Vercel domain.
3. **Route Refresh**:
   - Navigate to `/rfq-tracker` or `/marketplace` and refresh the page; it should load properly without 404 errors.
