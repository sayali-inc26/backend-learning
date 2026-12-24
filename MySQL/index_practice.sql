USE startersql;

SELECT * FROM users;

SHOW INDEXES FROM users;
CREATE INDEX idx_email ON users(email);

CREATE INDEX idx_gender_salary ON users(gender, salary);

SELECT * FROM users
WHERE gender = 'Female' AND salary > 70000;