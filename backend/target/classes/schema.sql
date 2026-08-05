-- AI Interview Preparation Portal - Database Schema
-- Compatible with MySQL 8.0+ and H2 In-Memory DB

-- 1. Roles Table
CREATE TABLE IF NOT EXISTS roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE
);

-- 2. Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    target_role VARCHAR(100),
    experience_level VARCHAR(50) DEFAULT 'MID',
    is_verified BOOLEAN DEFAULT FALSE,
    is_blocked BOOLEAN DEFAULT FALSE,
    verification_token VARCHAR(255),
    reset_token VARCHAR(255),
    reset_token_expiry DATETIME,
    avatar_url VARCHAR(500),
    current_streak INT DEFAULT 0,
    max_streak INT DEFAULT 0,
    last_active_date DATE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 3. User Roles Join Table
CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role_id INT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

-- 4. Resumes Table
CREATE TABLE IF NOT EXISTS resumes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    file_url VARCHAR(500) NOT NULL,
    cloudinary_public_id VARCHAR(255),
    extracted_text CLOB,
    extracted_skills VARCHAR(4000),
    parsed_summary VARCHAR(4000),
    ats_score INT DEFAULT 75,
    ats_feedback VARCHAR(4000),
    improvement_tips VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 5. Interviews Table
CREATE TABLE IF NOT EXISTS interviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(150) NOT NULL,
    category VARCHAR(50) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    target_company VARCHAR(100),
    status VARCHAR(20) DEFAULT 'IN_PROGRESS',
    duration_minutes INT DEFAULT 30,
    total_questions INT DEFAULT 5,
    overall_score DOUBLE DEFAULT 0.0,
    feedback_summary VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    completed_at DATETIME,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 6. Questions Table
CREATE TABLE IF NOT EXISTS questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    interview_id BIGINT,
    category VARCHAR(50) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    question_text VARCHAR(4000) NOT NULL,
    ideal_answer VARCHAR(4000),
    key_points VARCHAR(4000),
    is_saved BOOLEAN DEFAULT FALSE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (interview_id) REFERENCES interviews(id) ON DELETE CASCADE
);

-- 7. Answers Table
CREATE TABLE IF NOT EXISTS answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    interview_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    user_answer VARCHAR(4000),
    voice_audio_url VARCHAR(500),
    score DOUBLE DEFAULT 0.0,
    technical_accuracy DOUBLE DEFAULT 0.0,
    clarity_score DOUBLE DEFAULT 0.0,
    ai_feedback VARCHAR(4000),
    strengths VARCHAR(4000),
    weaknesses VARCHAR(4000),
    improvement_tips VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (interview_id) REFERENCES interviews(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
);

-- 8. Coding Questions Table
CREATE TABLE IF NOT EXISTS coding_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    slug VARCHAR(200) NOT NULL UNIQUE,
    topic VARCHAR(50) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    description VARCHAR(4000) NOT NULL,
    constraints_text VARCHAR(4000),
    starter_code_java VARCHAR(4000),
    starter_code_python VARCHAR(4000),
    starter_code_javascript VARCHAR(4000),
    sample_input VARCHAR(4000),
    sample_output VARCHAR(4000),
    test_cases_json VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 9. Coding Submissions Table
CREATE TABLE IF NOT EXISTS coding_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    coding_question_id BIGINT NOT NULL,
    language VARCHAR(20) NOT NULL,
    code_body CLOB NOT NULL,
    status VARCHAR(30) NOT NULL,
    execution_time_ms INT,
    memory_used_kb INT,
    pass_count INT DEFAULT 0,
    total_test_cases INT DEFAULT 0,
    error_log VARCHAR(4000),
    submitted_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (coding_question_id) REFERENCES coding_questions(id) ON DELETE CASCADE
);

-- 10. Aptitude Questions Table
CREATE TABLE IF NOT EXISTS aptitude_questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(50) NOT NULL,
    topic VARCHAR(100) NOT NULL,
    difficulty VARCHAR(20) NOT NULL,
    question_text VARCHAR(4000) NOT NULL,
    option_a VARCHAR(500) NOT NULL,
    option_b VARCHAR(500) NOT NULL,
    option_c VARCHAR(500) NOT NULL,
    option_d VARCHAR(500) NOT NULL,
    correct_option VARCHAR(10) NOT NULL,
    explanation VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 11. Aptitude Submissions Table
CREATE TABLE IF NOT EXISTS aptitude_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    aptitude_question_id BIGINT NOT NULL,
    selected_option VARCHAR(10) NOT NULL,
    is_correct BOOLEAN NOT NULL,
    submitted_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (aptitude_question_id) REFERENCES aptitude_questions(id) ON DELETE CASCADE
);

-- 12. Reports Table
CREATE TABLE IF NOT EXISTS reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    report_type VARCHAR(30) NOT NULL,
    total_interviews_taken INT DEFAULT 0,
    avg_score DOUBLE DEFAULT 0.0,
    technical_readiness_percentage DOUBLE DEFAULT 0.0,
    behavioral_readiness_percentage DOUBLE DEFAULT 0.0,
    top_skills VARCHAR(4000),
    area_of_improvement VARCHAR(4000),
    report_data_json VARCHAR(4000),
    generated_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 13. Notifications Table
CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(150) NOT NULL,
    message VARCHAR(4000) NOT NULL,
    type VARCHAR(30) DEFAULT 'INFO',
    is_read BOOLEAN DEFAULT FALSE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 14. Feedback Table
CREATE TABLE IF NOT EXISTS feedback (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    rating INT NOT NULL,
    comments VARCHAR(4000),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
