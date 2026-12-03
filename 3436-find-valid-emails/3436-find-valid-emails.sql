# Write your MySQL query statement below
SELECT
    user_id,email
FROM Users
Where email REGEXP '^[A-Za-z0-9_]+@[A-Za-z]+\\.com$'
order by user_id ASC;