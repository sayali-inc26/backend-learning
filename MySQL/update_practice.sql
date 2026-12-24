USE startersql;

SELECT * FROM users;

SELECT gender,name FROM users;
SELECT * FROM users WHERE gender!='Male';

SELECT * FROM users WHERE date_of_birth < '1995-09-09';

SELECT * FROM users WHERE date_of_birth BETWEEN '1995-09-09' AND '1999-09-09';

SELECT * FROM users WHERE name in ('Manav','Yash');

SELECT * FROM users WHERE gender = 'Male' AND salary > '70000';

SELECT * FROM users WHERE gender = 'Male' OR gender = 'Other' ORDER BY date_of_birth DESC LIMIt 300;

UPDATE users SET  salary=salary+10000 WHERE salary<60000;