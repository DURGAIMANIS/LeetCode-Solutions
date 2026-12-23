# Confirmation Rate

Problem Number: 1934

Difficulty: Medium

Language: 1SELECT
2    s.user_id,
3    ROUND(
4        IFNULL(
5            (SELECT COUNT(*)
6             FROM Confirmations c2
7             WHERE s.user_id = c2.user_id
8               AND c2.action = 'confirmed')
9            /
10            (SELECT COUNT(*)
11             FROM Confirmations c2
12             WHERE s.user_id = c2.user_id),
13            0
14        ),
15        2
16    ) AS 'confirmation_rate'
17FROM Signups s;

Problem URL:
https://leetcode.com/problems/confirmation-rate/

Submission Date:
2026-12-23 04:41:40

Generated automatically by LeetSync.
