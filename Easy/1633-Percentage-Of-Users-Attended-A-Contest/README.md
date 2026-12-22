# Percentage of Users Attended a Contest

Problem Number: 1633

Difficulty: Easy

Language: 1# Write your MySQL query statement below
2select r.contest_id,round(((count(DISTINCT r.user_id) / (select count(*) from Users)) * 100),2) as percentage
3from Users u
4left join Register r
5on r.user_id=u.user_id
6where r.contest_id is not null
7group by contest_id
8ORDER BY percentage DESC, r.contest_id ASC;
9

Problem URL:
https://leetcode.com/problems/percentage-of-users-attended-a-contest/

Submission Date:
2026-12-22 07:13:08

Generated automatically by LeetSync.
