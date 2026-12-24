# Department Top Three Salaries

Problem Number: 185

Difficulty: Hard

Language: 1# Write your MySQL query statement below
2select d.name as Department,e.name as Employee,e.salary as Salary
3from Employee e
4join Department d
5on e.departmentId=d.id
6where 3>(
7    select count(distinct salary)
8    from Employee e2
9    where e2.departmentId=e.departmentId
10    and e2.salary>e.salary
11);

Problem URL:
https://leetcode.com/problems/department-top-three-salaries/

Submission Date:
2026-12-24 06:47:15

Generated automatically by LeetSync.
