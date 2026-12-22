# Employee Bonus

Problem Number: 577

Difficulty: Easy

Language: 1# Write your MySQL query statement below
2select e.name,b.bonus
3from Employee e
4left join Bonus b
5on e.empId=b.empId
6where b.bonus<1000 or b.bonus is null;

Problem URL:
https://leetcode.com/problems/employee-bonus/

Submission Date:
2026-12-22 06:41:55

Generated automatically by LeetSync.
