# Write your MySQL query statement below
SELECT
    product_id,product_name, description
FROM products
Where description REGEXP '(?-i)\\bSN[0-9]{4}-[0-9]{4}\\b'
Order by product_id ASC;