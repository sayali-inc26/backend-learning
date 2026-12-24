USE startersql;

DELETE FROM users WHERE id=5;
SELECT * FROM users;
SELECT * FROM addresses;

SELECT user_id, users.name , addresses.city , addresses.state 
FROM users 
-- INNER JOIN  addresses ON users.id = addresses.user_id;
 
-- LEFT JOIN addresses ON users.id = addresses.user_id;
RIGHT JOIN addresses ON users.id = addresses.user_id;