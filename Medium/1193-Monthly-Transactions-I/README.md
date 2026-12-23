# Monthly Transactions I

Problem Number: 1193

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2select 
3  DATE_FORMAT(trans_date, '%Y-%m') AS month,
4  country,count(*) AS trans_count,
5  sum(amount) AS approved_count,
6  sum(t.state='approved') AS trans_total_amount,
7  SUM(CASE WHEN state = 'approved' THEN amount ELSE 0 END) AS approved_total_amount
8from Transactions t
9GROUP BY DATE_FORMAT(trans_date, '%Y-%m'), country;

Problem URL:
https://leetcode.com/problems/monthly-transactions-i/

Submission Date:
2026-12-23 04:49:37

Generated automatically by LeetSync.
