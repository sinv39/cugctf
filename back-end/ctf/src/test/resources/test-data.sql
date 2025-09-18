-- 测试数据库初始化脚本

-- 插入测试用户
INSERT INTO users (email, username, password, role_key, status) VALUES 
('test@example.com', 'testuser', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFOSlwqmW8.5LlQ5Lz2kGzW', 'STUDENT', 'ACTIVE'),
('admin@example.com', 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFOSlwqmW8.5LlQ5Lz2kGzW', 'ADMIN', 'ACTIVE');

-- 插入测试队伍
INSERT INTO teams (name, captain_id, status) VALUES 
('测试队伍1', 1, 'ACTIVE'),
('测试队伍2', 2, 'ACTIVE');

-- 插入测试队伍成员
INSERT INTO team_members (team_id, user_id, role) VALUES 
(1, 1, 'CAPTAIN'),
(2, 2, 'CAPTAIN');

-- 插入测试比赛
INSERT INTO competitions (name, description, start_time, end_time, status, created_by) VALUES 
('测试比赛1', '这是一个测试比赛', '2024-01-01 10:00:00', '2024-01-02 18:00:00', 'UPCOMING', 2),
('测试比赛2', '这是另一个测试比赛', '2024-02-01 10:00:00', '2024-02-02 18:00:00', 'ONGOING', 2);

-- 插入测试题目
INSERT INTO problems (competition_id, name, description, type, category, difficulty, max_score, min_score, current_max_score, decay_factor, flag, is_open) VALUES 
(1, '测试题目1', '这是一个测试题目', 'STATIC', 'MISC', 'EASY', 100, 10, 100, 1.00, 'flag{test1}', true),
(2, '测试题目2', '这是另一个测试题目', 'DYNAMIC', 'WEB', 'MEDIUM', 200, 20, 200, 0.95, 'flag{test2}', true);

-- 插入测试训练题目
INSERT INTO practice_problems (name, description, type, category, difficulty, flag, is_public, is_active, created_by) VALUES 
('训练题目1', '这是一个训练题目', 'STATIC', 'MISC', 'EASY', 'flag{practice1}', true, true, 2),
('训练题目2', '这是另一个训练题目', 'DYNAMIC', 'PWN', 'HARD', 'flag{practice2}', true, true, 2);
