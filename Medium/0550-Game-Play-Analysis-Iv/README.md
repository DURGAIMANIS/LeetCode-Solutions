# Game Play Analysis IV

Problem Number: 550

Difficulty: Medium

Language: 1# Write your MySQL query statement below
2SELECT
3    ROUND(
4        COUNT(DISTINCT a.player_id) * 1.0 /
5        (SELECT COUNT(DISTINCT player_id)
6         FROM Activity),
7        2
8    ) AS fraction
9FROM Activity a
10JOIN (
11    SELECT
12        player_id,
13        MIN(event_date) AS first_date
14    FROM Activity
15    GROUP BY player_id
16) f
17ON a.player_id = f.player_id
18WHERE a.event_date = DATE_ADD(f.first_date, INTERVAL 1 DAY);

Problem URL:
https://leetcode.com/problems/game-play-analysis-iv/

Submission Date:
2026-12-23 15:18:32

Generated automatically by LeetSync.
