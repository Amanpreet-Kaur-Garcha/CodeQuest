CREATE DATABASE codequest;
USE codequest;

CREATE TABLE users(
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN','STUDENT') DEFAULT 'STUDENT',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE problems(
    problem_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    difficulty ENUM('Easy','Medium','Hard'),
    topic VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE submissions(
    submission_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT, problem_id INT,
    solution TEXT,
    status ENUM('Solved','Attempted'),
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

	FOREIGN KEY(user_id)
    REFERENCES users(user_id),

	FOREIGN KEY(problem_id)
    REFERENCES problems(problem_id)
);

CREATE TABLE progress(
    progress_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    problem_id INT,
    completed BOOLEAN DEFAULT FALSE,
    completed_at TIMESTAMP,

	FOREIGN KEY(user_id)
    REFERENCES users(user_id),
    
	FOREIGN KEY(problem_id)
    REFERENCES problems(problem_id)
);

SHOW TABLES:

CREATE TABLE topics (
    topic_id INT PRIMARY KEY AUTO_INCREMENT,
    topic_name VARCHAR(100) UNIQUE NOT NULL
);

INSERT INTO topics(topic_name) VALUES
    ('Arrays'),
    ('Strings'),
    ('Linked List'),
    ('Stack'),
    ('Queue'),
    ('Tree'),
    ('Graph'),
    ('Dynamic Programming'),
    ('Greedy'),
    ('Backtracking'),
    ('Recursion'),
    ('Binary Search'),
    ('Sorting'),
    ('Hashing'),
    ('Math')
;

ALTER TABLE problems DROP COLUMN topic;
ALTER TABLE problems ADD COLUMN topic_id INT;
ALTER TABLE problems ADD CONSTRAINT fk_problem_topic FOREIGN KEY(topic_id) REFERENCES topics(topic_id);
ALTER TABLE problems MODIFY difficulty ENUM('EASY','MEDIUM','HARD');