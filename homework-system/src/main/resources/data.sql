INSERT INTO students(student_id, name, password, admin) VALUES
('2023001','Alice','123456',FALSE),
('2023002','Bob','123456',FALSE),
('2023003','Carol','123456',FALSE),
('admin','Monitor','admin123',TRUE);

INSERT INTO assignments(title, description, deadline) VALUES
('第一次作业','请提交课程作业', DATEADD('DAY',7,CURRENT_TIMESTAMP));
