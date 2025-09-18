-- CUGCTF 数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS evaluation_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE evaluation_system;

-- 用户表
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    avatar TEXT NULL,
    role_key ENUM('STUDENT', 'ADMIN') NOT NULL DEFAULT 'STUDENT',
    status ENUM('ACTIVE', 'BANNED') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 队伍表
DROP TABLE IF EXISTS teams;
CREATE TABLE teams (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    captain_id BIGINT NOT NULL,
    status ENUM('ACTIVE', 'DISSOLVED') NOT NULL DEFAULT 'ACTIVE',
    dissolved_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 队伍成员表
DROP TABLE IF EXISTS team_members;
CREATE TABLE team_members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    team_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    role ENUM('CAPTAIN', 'MEMBER') NOT NULL DEFAULT 'MEMBER',
    joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_team_user (team_id, user_id)
);

-- 队伍邀请表
DROP TABLE IF EXISTS team_invitations;
CREATE TABLE team_invitations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    team_id BIGINT NOT NULL,
    inviter_id BIGINT NOT NULL,
    invitee_id BIGINT NOT NULL,
    status ENUM('PENDING', 'ACCEPTED', 'REJECTED', 'EXPIRED') NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    responded_at TIMESTAMP NULL,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    FOREIGN KEY (inviter_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (invitee_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 比赛表
DROP TABLE IF EXISTS competitions;
CREATE TABLE competitions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    status ENUM('UPCOMING', 'ONGOING', 'FINISHED') NOT NULL DEFAULT 'UPCOMING',
    created_by BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id)
);

-- 比赛报名表
DROP TABLE IF EXISTS competition_registrations;
CREATE TABLE competition_registrations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    competition_id BIGINT NOT NULL,
    team_id BIGINT NOT NULL,
    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (competition_id) REFERENCES competitions(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    UNIQUE KEY uk_competition_team (competition_id, team_id)
);

-- 题目表
DROP TABLE IF EXISTS problems;
CREATE TABLE problems (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    competition_id BIGINT NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    type ENUM('STATIC', 'DYNAMIC') NOT NULL,
    category ENUM('MISC', 'REVERSE', 'CRYPTO', 'PWN', 'WEB') NOT NULL,
    difficulty ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL,
    max_score INT NOT NULL DEFAULT 100,
    min_score INT NOT NULL DEFAULT 10,
    current_max_score INT NOT NULL DEFAULT 100,
    decay_factor DECIMAL(3,2) NOT NULL DEFAULT 1.00,
    flag VARCHAR(500) NOT NULL,
    file_path VARCHAR(500) NULL,
    docker_image VARCHAR(200) NULL,
    is_open BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (competition_id) REFERENCES competitions(id) ON DELETE CASCADE
);

-- 题目提交表
DROP TABLE IF EXISTS problem_submissions;
CREATE TABLE problem_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_id BIGINT NOT NULL,
    team_id BIGINT NOT NULL,
    submitted_by BIGINT NOT NULL,
    answer VARCHAR(500) NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    score INT NOT NULL DEFAULT 0,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (problem_id) REFERENCES problems(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    FOREIGN KEY (submitted_by) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_team_problem (team_id, problem_id)
);

-- 比赛公告表
DROP TABLE IF EXISTS competition_announcements;
CREATE TABLE competition_announcements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    competition_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    created_by BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (competition_id) REFERENCES competitions(id) ON DELETE CASCADE,
    FOREIGN KEY (created_by) REFERENCES users(id)
);

-- 消息表
DROP TABLE IF EXISTS messages;
CREATE TABLE messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    type ENUM('INVITATION', 'ANNOUNCEMENT', 'SYSTEM') NOT NULL,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    related_id BIGINT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 容器实例表
DROP TABLE IF EXISTS container_instances;
CREATE TABLE container_instances (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_id BIGINT NOT NULL,
    team_id BIGINT NOT NULL,
    container_id VARCHAR(100) NULL,
    status ENUM('STOPPED', 'STARTING', 'RUNNING', 'STOPPING') NOT NULL DEFAULT 'STOPPED',
    access_url VARCHAR(500) NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (problem_id) REFERENCES problems(id) ON DELETE CASCADE,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
    UNIQUE KEY uk_team_problem (team_id, problem_id)
);

-- 训练题目表
DROP TABLE IF EXISTS practice_problems;
CREATE TABLE practice_problems (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    type ENUM('STATIC', 'DYNAMIC') NOT NULL,
    category ENUM('MISC', 'REVERSE', 'CRYPTO', 'PWN', 'WEB') NOT NULL,
    difficulty ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL,
    flag VARCHAR(500) NOT NULL,
    file_path VARCHAR(500) NULL,
    file_url VARCHAR(500) NULL,
    docker_image VARCHAR(200) NULL,
    is_public BOOLEAN NOT NULL DEFAULT TRUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_by BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id)
);

-- 训练提交记录表
DROP TABLE IF EXISTS practice_submissions;
CREATE TABLE practice_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    answer VARCHAR(500) NOT NULL,
    is_correct BOOLEAN NOT NULL DEFAULT FALSE,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (problem_id) REFERENCES practice_problems(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- AI助手交互记录表
DROP TABLE IF EXISTS ai_interactions;
CREATE TABLE ai_interactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    problem_id BIGINT NULL,
    practice_problem_id BIGINT NULL,
    question TEXT NOT NULL,
    answer TEXT NOT NULL,
    hints TEXT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (problem_id) REFERENCES problems(id) ON DELETE SET NULL,
    FOREIGN KEY (practice_problem_id) REFERENCES practice_problems(id) ON DELETE SET NULL
);

-- 训练容器实例表
DROP TABLE IF EXISTS practice_container_instances;
CREATE TABLE practice_container_instances (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    problem_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    container_id VARCHAR(100) NULL,
    status ENUM('STOPPED', 'STARTING', 'RUNNING', 'STOPPING') NOT NULL DEFAULT 'STOPPED',
    access_url VARCHAR(500) NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (problem_id) REFERENCES practice_problems(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_problem (user_id, problem_id)
);

-- 刷新令牌表
DROP TABLE IF EXISTS refresh_tokens;
CREATE TABLE refresh_tokens (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    token VARCHAR(255) NOT NULL UNIQUE,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 创建索引
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role_key ON users(role_key);
CREATE INDEX idx_users_status ON users(status);

CREATE INDEX idx_teams_captain_id ON teams(captain_id);
CREATE INDEX idx_teams_status ON teams(status);

CREATE INDEX idx_team_members_team_id ON team_members(team_id);
CREATE INDEX idx_team_members_user_id ON team_members(user_id);

CREATE INDEX idx_team_invitations_team_id ON team_invitations(team_id);
CREATE INDEX idx_team_invitations_invitee_id ON team_invitations(invitee_id);
CREATE INDEX idx_team_invitations_status ON team_invitations(status);

CREATE INDEX idx_competitions_status ON competitions(status);
CREATE INDEX idx_competitions_start_end_time ON competitions(start_time, end_time);

CREATE INDEX idx_problems_competition_id ON problems(competition_id);
CREATE INDEX idx_problems_type ON problems(type);
CREATE INDEX idx_problems_category ON problems(category);
CREATE INDEX idx_problems_difficulty ON problems(difficulty);
CREATE INDEX idx_problems_is_open ON problems(is_open);

CREATE INDEX idx_problem_submissions_problem_id ON problem_submissions(problem_id);
CREATE INDEX idx_problem_submissions_team_id ON problem_submissions(team_id);
CREATE INDEX idx_problem_submissions_submitted_by ON problem_submissions(submitted_by);
CREATE INDEX idx_problem_submissions_submitted_at ON problem_submissions(submitted_at);

CREATE INDEX idx_messages_receiver_id ON messages(receiver_id);
CREATE INDEX idx_messages_sender_id ON messages(sender_id);
CREATE INDEX idx_messages_is_read ON messages(is_read);

CREATE INDEX idx_container_instances_team_id ON container_instances(team_id);
CREATE INDEX idx_container_instances_problem_id ON container_instances(problem_id);
CREATE INDEX idx_container_instances_status ON container_instances(status);

CREATE INDEX idx_practice_problems_category ON practice_problems(category);
CREATE INDEX idx_practice_problems_difficulty ON practice_problems(difficulty);
CREATE INDEX idx_practice_problems_is_public ON practice_problems(is_public);
CREATE INDEX idx_practice_problems_is_active ON practice_problems(is_active);
CREATE INDEX idx_practice_problems_type ON practice_problems(type);
CREATE INDEX idx_practice_problems_created_by ON practice_problems(created_by);

CREATE INDEX idx_practice_submissions_user_id ON practice_submissions(user_id);
CREATE INDEX idx_practice_submissions_problem_id ON practice_submissions(problem_id);
CREATE INDEX idx_practice_submissions_submitted_at ON practice_submissions(submitted_at);

CREATE INDEX idx_ai_interactions_user_id ON ai_interactions(user_id);
CREATE INDEX idx_ai_interactions_created_at ON ai_interactions(created_at);

CREATE INDEX idx_practice_container_instances_user_id ON practice_container_instances(user_id);
CREATE INDEX idx_practice_container_instances_problem_id ON practice_container_instances(problem_id);
CREATE INDEX idx_practice_container_instances_status ON practice_container_instances(status);

CREATE INDEX idx_refresh_tokens_user_id ON refresh_tokens(user_id);
CREATE INDEX idx_refresh_tokens_token ON refresh_tokens(token);
CREATE INDEX idx_refresh_tokens_expires_at ON refresh_tokens(expires_at);

-- 插入默认管理员账户
INSERT INTO users (email, username, password, role_key, status) VALUES 
('admin@cugctf.com', 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFOSlwqmW8.5LlQ5Lz2kGzW', 'ADMIN', 'ACTIVE')
ON DUPLICATE KEY UPDATE email = email;