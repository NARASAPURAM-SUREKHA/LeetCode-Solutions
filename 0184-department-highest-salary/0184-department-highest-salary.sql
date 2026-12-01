# Write your MySQL query statement below
SELECT d.Name as Department,e.Name as Employee,e.Salary as Salary
FROM Employee e
JOIN Department d on e.DepartmentId=d.Id
WHERE (e.DepartmentId, e.Salary) in(SELECT DepartmentId,max(Salary)From Employee group by   DepartmentId);