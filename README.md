# AI Interview Preparation Portal 🚀

An enterprise-grade, production-ready full-stack web application designed to help developers and software engineers ace technical, HR, behavioral, coding, and company-specific interviews using **Google Gemini AI**, **Cloudinary PDF resume parsing**, and **interactive algorithmic coding sandboxes**.

---

## 🌟 Tech Stack

### Frontend
- **Framework**: React 18 + Vite
- **Styling**: Tailwind CSS (Dark Mode + Glassmorphism UI)
- **Routing**: React Router DOM v6
- **HTTP Client**: Axios (JWT Interceptor pre-configured)
- **Data Visualization**: Chart.js + React-Chartjs-2
- **Animations**: Framer Motion
- **Form Validation**: React Hook Form

### Backend
- **Language**: Java 21
- **Framework**: Spring Boot 3.2.3
- **Security**: Spring Security + JWT Authentication
- **ORM / Persistence**: Spring Data JPA + Hibernate
- **Database**: MySQL 8.0
- **Utilities**: Lombok, Apache PDFBox (Resume text extraction)

### Integrations & DevOps
- **AI Integration**: Google Gemini API (`gemini-1.5-flash`)
- **Cloud Storage**: Cloudinary SDK (PDF resume uploads)
- **Containerization**: Docker & Docker Compose (MySQL + Spring Boot + Nginx)
- **Deployment**: Vercel (Frontend), Render (Backend), Managed MySQL

---

## 📁 Complete Folder Structure

```text
ai-interview-prep-portal/
├── docker-compose.yml
├── .env.example
├── README.md
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/aiportal/
│       │   │   ├── AiInterviewApplication.java
│       │   │   ├── controller/
│       │   │   │   ├── AdminController.java
│       │   │   │   ├── AiQuestionController.java
│       │   │   │   ├── AnalyticsController.java
│       │   │   │   ├── AuthController.java
│       │   │   │   ├── CodingPracticeController.java
│       │   │   │   ├── InterviewController.java
│       │   │   │   ├── NotificationController.java
│       │   │   │   ├── ResumeController.java
│       │   │   │   └── UserController.java
│       │   │   ├── exception/
│       │   │   │   ├── BadRequestException.java
│       │   │   │   ├── GlobalExceptionHandler.java
│       │   │   │   ├── ResourceNotFoundException.java
│       │   │   │   └── UnauthorizedException.java
│       │   │   ├── model/
│       │   │   │   ├── Answer.java
│       │   │   │   ├── CodingQuestion.java
│       │   │   │   ├── CodingSubmission.java
│       │   │   │   ├── ERole.java
│       │   │   │   ├── Feedback.java
│       │   │   │   ├── Interview.java
│       │   │   │   ├── Notification.java
│       │   │   │   ├── Question.java
│       │   │   │   ├── Report.java
│       │   │   │   ├── Resume.java
│       │   │   │   ├── Role.java
│       │   │   │   └── User.java
│       │   │   ├── payload/
│       │   │   │   ├── AiQuestionRequest.java
│       │   │   │   ├── AiQuestionResponse.java
│       │   │   │   ├── AnswerEvaluationResponse.java
│       │   │   │   ├── ChangePasswordRequest.java
│       │   │   │   ├── CodeExecutionResult.java
│       │   │   │   ├── CodeSubmissionRequest.java
│       │   │   │   ├── ForgotPasswordRequest.java
│       │   │   │   ├── JwtResponse.java
│       │   │   │   ├── LoginRequest.java
│       │   │   │   ├── MessageResponse.java
│       │   │   │   ├── ProfileUpdateRequest.java
│       │   │   │   ├── RegisterRequest.java
│       │   │   │   ├── ResetPasswordRequest.java
│       │   │   │   └── StartInterviewRequest.java
│       │   │   ├── repository/
│       │   │   │   ├── AnswerRepository.java
│       │   │   │   ├── CodingQuestionRepository.java
│       │   │   │   ├── CodingSubmissionRepository.java
│       │   │   │   ├── FeedbackRepository.java
│       │   │   │   ├── InterviewRepository.java
│       │   │   │   ├── NotificationRepository.java
│       │   │   │   ├── QuestionRepository.java
│       │   │   │   ├── ReportRepository.java
│       │   │   │   ├── ResumeRepository.java
│       │   │   │   ├── RoleRepository.java
│       │   │   │   └── UserRepository.java
│       │   │   ├── security/
│       │   │   │   ├── JwtAuthEntryPoint.java
│       │   │   │   ├── JwtAuthTokenFilter.java
│       │   │   │   ├── JwtUtils.java
│       │   │   │   ├── UserDetailsImpl.java
│       │   │   │   ├── UserDetailsServiceImpl.java
│       │   │   │   └── WebSecurityConfig.java
│       │   │   └── service/
│       │   │       ├── AdminService.java
│       │   │       ├── AiQuestionService.java
│       │   │       ├── AnalyticsService.java
│       │   │       ├── AuthService.java
│       │   │       ├── CodingPracticeService.java
│       │   │       ├── InterviewService.java
│       │   │       ├── NotificationService.java
│       │   │       ├── ResumeService.java
│       │   │       ├── UserService.java
│       │   │       ├── ai/GeminiAiService.java
│       │   │       └── storage/
│       │   │           ├── CloudinaryStorageService.java
│       │   │           └── ResumeParserService.java
│       │   └── resources/
│       │       ├── application.yml
│       │       ├── data.sql
│       │       └── schema.sql
│       └── test/java/com/aiportal/
│           ├── security/JwtUtilsTest.java
│           └── service/InterviewServiceTest.java
└── frontend/
    ├── Dockerfile
    ├── index.html
    ├── nginx.conf
    ├── package.json
    ├── postcss.config.js
    ├── tailwind.config.js
    ├── vite.config.js
    └── src/
        ├── App.jsx
        ├── App.test.jsx
        ├── index.css
        ├── main.jsx
        ├── components/
        │   ├── AdminRoutes.jsx
        │   ├── Footer.jsx
        │   ├── Loader.jsx
        │   ├── Modal.jsx
        │   ├── Navbar.jsx
        │   ├── ProtectedRoutes.jsx
        │   └── Sidebar.jsx
        ├── context/
        │   ├── AuthContext.jsx
        │   └── ThemeContext.jsx
        ├── pages/
        │   ├── AdminDashboardPage.jsx
        │   ├── AiGeneratorPage.jsx
        │   ├── AnalyticsPage.jsx
        │   ├── CodingPracticePage.jsx
        │   ├── DashboardPage.jsx
        │   ├── ForgotPasswordPage.jsx
        │   ├── InterviewResultPage.jsx
        │   ├── InterviewSessionPage.jsx
        │   ├── InterviewStartPage.jsx
        │   ├── LandingPage.jsx
        │   ├── LoginPage.jsx
        │   ├── NotFoundPage.jsx
        │   ├── NotificationsPage.jsx
        │   ├── ProfilePage.jsx
        │   ├── RegisterPage.jsx
        │   ├── ResetPasswordPage.jsx
        │   └── ResumePage.jsx
        └── services/
            └── api.js
```

---

## 🗄️ Database Schema & Entities

The platform uses 12 normalized relational tables with full index coverage:
1. `roles`: Role definitions (`ROLE_STUDENT`, `ROLE_ADMIN`).
2. `users`: Core candidate profiles with BCrypt password hashes and verification tokens.
3. `user_roles`: Many-to-many security role mappings.
4. `resumes`: Cloudinary storage URLs, extracted PDF text, and parsed technical skills.
5. `interviews`: Mock interview session metadata, overall score, and completed timestamp.
6. `questions`: Generated questions, ideal answers, and saved bookmarks.
7. `answers`: Candidate written/spoken responses, AI scores, clarity rating, and strengths/weaknesses.
8. `coding_questions`: Algorithmic coding problem bank, constraints, test cases JSON, and multi-language starters.
9. `coding_submissions`: Code execution records, pass count, execution time (ms), and memory consumption.
10. `reports`: Weekly/Monthly analytics summaries and technical readiness scores.
11. `notifications`: Candidate alerts and interview reminders.
12. `feedback`: User platform ratings.

---

## ⚡ Setup & Local Run Instructions (VS Code)

### Prerequisites
- JDK 21+
- Node.js 18+
- MySQL 8.0+
- VS Code (with Java Extension Pack & Vite plugins)

### 1. Database Setup
Start your local MySQL service and run `schema.sql` and `data.sql`:
```bash
mysql -u root -p < backend/src/main/resources/schema.sql
mysql -u root -p ai_interview_db < backend/src/main/resources/data.sql
```

### 2. Backend Setup
Navigate to `backend/` and launch the Spring Boot app:
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
*Backend runs on `http://localhost:8080/api`*

Default Admin Credentials:
- **Email**: `admin@aiinterview.com`
- **Password**: `Admin@123`

### 3. Frontend Setup
In a new terminal window, navigate to `frontend/`:
```bash
cd frontend
npm install
npm run dev
```
*Frontend runs on `http://localhost:3000`*

---

## 🐳 Docker Deployment

To launch the complete stack with a single command:
```bash
docker-compose up --build
```
This starts:
- MySQL 8.0 Database container on port `3306`
- Spring Boot 3 Backend container on port `8080`
- React Nginx Web Server container on port `80`

---

## 🌐 Production Deployment Guide

### Backend → Render
1. Create a **Web Service** on Render.
2. Select **Docker** environment and link the repository `backend/Dockerfile`.
3. Set Environment Variables:
   - `SPRING_DATASOURCE_URL`: your production MySQL connection string.
   - `GEMINI_API_KEY`: your Google Gemini API Key.
   - `CLOUDINARY_CLOUD_NAME`, `CLOUDINARY_API_KEY`, `CLOUDINARY_API_SECRET`.

### Frontend → Vercel
1. Import `frontend/` directory into Vercel.
2. Set Build Settings:
   - **Framework Preset**: Vite
   - **Build Command**: `npm run build`
   - **Output Directory**: `dist`
3. Add Environment Variable:
   - `VITE_API_BASE_URL`: `https://<your-render-backend-url>/api`

---

## 🧪 Testing

Run backend JUnit test suite:
```bash
cd backend && mvn test
```

Run frontend component tests:
```bash
cd frontend && npm run test
```
