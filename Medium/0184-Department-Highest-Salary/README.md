# Department Highest Salary

Problem Number: 184

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2select d.name as Department,e.name as Employee,e.salary as Salary
3from Employee e
4join Department d on d.id=e.departmentId
5where e.salary = (
6    select max(e2.salary)
7    from Employee e2
8    where e2.departmentId = e.departmentId
9);

Problem URL:
https://leetcode.com/problems/department-highest-salary/

Submission Date:
2026-12-23 04:21:28

Generated automatically by LeetSync.
