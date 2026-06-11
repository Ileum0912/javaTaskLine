DROP DATABASE IF EXISTS workflow_db;
CREATE DATABASE workflow_db;
USE workflow_db;
SHOW DATABASES;

CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    login_id VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(50) NOT NULL
);
ALTER TABLE users
ADD COLUMN created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP;

CREATE TABLE projects (
    project_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    owner_id BIGINT NOT NULL,
    
	FOREIGN KEY (owner_id)
	REFERENCES users(user_id)
);
ALTER TABLE projects
ADD due_date DATE;
ALTER TABLE projects
ADD COLUMN created_at DATETIME
NOT NULL DEFAULT CURRENT_TIMESTAMP;


-- 프로젝트 참여자 테이블 생성 (users, projects 테이블 참조)
CREATE TABLE project_members (
    member_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    role VARCHAR(20) DEFAULT 'MEMBER',

    FOREIGN KEY (project_id) REFERENCES projects(project_id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,

    UNIQUE(project_id, user_id)
);


CREATE TABLE tasks (
    task_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_id BIGINT NOT NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    manager_id BIGINT,
    task_type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    start_date DATE,
    due_date DATE,

    FOREIGN KEY (project_id) REFERENCES projects(project_id) ON DELETE CASCADE,
    FOREIGN KEY (manager_id) REFERENCES users(user_id) ON DELETE SET NULL
);

-- 사용자 샘플 데이터 3명
INSERT INTO users (login_id, password, email, name) VALUES
('dongwon', '1234', 'dongwon@test.com', '이동원'),
('seouk', '1234', 'seouk@test.com', '이서욱'),
('jaemin', '1234', 'jaemin@test.com', '박재민');

-- 프로젝트 샘플 데이터 2개
INSERT INTO projects (project_name, description, owner_Id, due_date) VALUES
('워크플로우 매니저 앱 개발', '자바프로그래밍 팀 프로젝트입니다.', 1, '2026-12-31'),
('개인 연습 프로젝트', 'DB 및 API 테스트용 프로젝트입니다.', 2, '2026-11-30');

-- 프로젝트 참여자 배정 (1번 프로젝트에 3명 모두 참여)
INSERT INTO project_members (project_id, user_id) VALUES
(1, 1), -- 1번 프로젝트에 1번 유저(동원) 참여
(1, 2), -- 1번 프로젝트에 2번 유저(서욱) 참여
(1, 3); -- 1번 프로젝트에 3번 유저(재민) 참여

-- 업무(Task) 샘플 데이터 3개 (팀원별로 하나씩 배정)
INSERT INTO tasks (project_id, title, manager_id, task_type, status, priority) VALUES
(1, 'Spring Boot 서버 기본 세팅 및 DB 연동', 1, 'FEATURE', 'IN_PROGRESS', 'HIGH'),
(1, 'sys_config칸반보드 UI 화면 설계 및 구현', 2, 'DESIGN', 'TODO', 'MEDIUM'),
(1, 'MySQL DB 스키마 설계 및 더미 데이터 삽입', 3, 'FEATURE', 'DONE', 'HIGH');
-- 테이블별로 데이터가 잘 들어갔는지 확인
SELECT * FROM users;
SELECT * FROM projects;
SELECT * FROM tasks;
SELECT * FROM projects;
SELECT COUNT(*) FROM projects;