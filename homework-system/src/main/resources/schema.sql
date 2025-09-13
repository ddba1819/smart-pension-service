CREATE TABLE students (
  student_id VARCHAR(20) PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  password VARCHAR(100) NOT NULL,
  admin BOOLEAN DEFAULT FALSE
);

CREATE TABLE assignments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(100),
  description TEXT,
  deadline TIMESTAMP
);

CREATE TABLE submissions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  student_id VARCHAR(20),
  assignment_id INT,
  file_name VARCHAR(200),
  submit_time TIMESTAMP,
  status VARCHAR(20),
  UNIQUE(student_id, assignment_id)
);
