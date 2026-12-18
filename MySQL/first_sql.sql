CREATE DATABASE startersql;
USE startersql;
CREATE TABLE users(
	id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    gender ENUM('Male', 'Female','Other'),
    date_of_birth DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

SELECT * FROM users;

SELECT id,email FROM users;

RENAME table users to programmers;

RENAME table programmers to users;

-- SELECT * FROM users;
-- my mysql script 

ALTER TABLE users ADD column is_active BOOLEAN DEFAULT true;

SELECT * FROM users;
 
ALTER TABLE users DROP column is_active;
 
SELECT * FROM users;
  
ALTER TABLE users MODIFY column name VARCHAR(150);
 
ALTER TABLE users MODIFY column email VARCHAR(100) AFTER id;

SELECT * FROM users;

ALTER TABLE users MODIFY column id INT FIRST;

SELECT * FROM users;

INSERT INTO users VALUES (1,  'say@example.com','2003-03-26','Sayali','Female',  DEFAULT);

SELECT * FROM users;

ALTER TABLE users
MODIFY COLUMN id INT AUTO_INCREMENT ;

INSERT INTO users (name, email, gender, date_of_birth) VALUES ('Bob', 'bob@example.com', 'Male', '1990-11-23');

SELECT * FROM users;

INSERT INTO users (name, email, gender, date_of_birth) VALUES
('Gauri', 'gauri@example.com', 'Female', '2003-12-10'),
('Aarya', 'aarya@example.com', 'Female', '2002-11-22'),
('Anjali', 'anjali@example.com','Female', '2002-12-02');
SELECT * FROM users;
