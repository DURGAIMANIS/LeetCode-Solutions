# Managers with at Least 5 Direct Reports

Problem Number: 570

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2select name
3from Employee e
4where e.id  in (
5    select e2.managerId
6    from Employee e2
7    WHERE managerId IS NOT NULL
8    group by e2.managerId
9    having count(e2.managerId)>=5
10);

Problem URL:
https://leetcode.com/problems/managers-with-at-least-5-direct-reports/

Submission Date:
2026-12-23 04:27:37

Generated automatically by LeetSync.
