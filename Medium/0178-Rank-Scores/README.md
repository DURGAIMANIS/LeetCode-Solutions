# Rank Scores

Problem Number: 178

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2SELECT
3    s1.score,
4    (
5        SELECT COUNT(DISTINCT s2.score)
6        FROM Scores s2
7        WHERE s2.score >= s1.score
8    ) AS 'rank'
9FROM Scores s1
10ORDER BY s1.score DESC;

Problem URL:
https://leetcode.com/problems/rank-scores/

Submission Date:
2026-12-23 04:15:01

Generated automatically by LeetSync.
