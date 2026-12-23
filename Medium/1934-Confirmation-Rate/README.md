# Confirmation Rate

Problem Number: 1934

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2select s.user_id,round(ifnull((select COUNT(*) from Confirmations c2 where s.user_id=c2.user_id and c2.action ='confirmed') / (select COUNT(*) from Confirmations c2 where s.user_id=c2.user_id) ,0),2) as 'confirmation_rate'
3from Signups s;

Problem URL:
https://leetcode.com/problems/confirmation-rate/

Submission Date:
2026-12-23 04:38:23

Generated automatically by LeetSync.
