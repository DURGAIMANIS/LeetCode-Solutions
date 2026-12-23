# Monthly Transactions I

Problem Number: 1193

Difficulty: Medium

Language: 1SELECT
2    DATE_FORMAT(t.trans_date, '%Y-%m') AS month,
3    t.country,
4    COUNT(*) AS trans_count,
5    SUM(t.state = 'approved') AS approved_count,
6    SUM(t.amount) AS trans_total_amount,
7
8    IFNULL(
9        (SELECT SUM(t1.amount)
10         FROM Transactions t1
11         WHERE t1.state = 'approved'
12           AND MONTH(t1.trans_date) = MONTH(t.trans_date)
13           AND YEAR(t1.trans_date) = YEAR(t.trans_date)
14           AND t1.country <=> t.country
15        ), 0
16    ) AS approved_total_amount
17
18FROM Transactions t
19GROUP BY DATE_FORMAT(t.trans_date, '%Y-%m'), t.country;

Problem URL:
https://leetcode.com/problems/monthly-transactions-i/

Submission Date:
2026-12-23 04:51:29

Generated automatically by LeetSync.
