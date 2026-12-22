# Trips and Users

Problem Number: 262

Difficulty: Hard

Language: 1# Write your MySQL query statement below
2select t.request_at as Day,round(sum(
3    case
4    when t.status in ('cancelled_by_driver','cancelled_by_client')
5    then 1
6    else 0
7    end 
8) / count(*), 2) as 'Cancellation Rate'
9from Trips t
10
11join Users t1 on t1.users_id=t.client_id
12join Users t2 on t2.users_id=t.driver_id
13where t1.banned = 'No' and t2.banned='No' and t.request_at between "2013-10-01" and "2013-10-03"
14GROUP BY t.request_at
15order by t.request_at;
16

Problem URL:
https://leetcode.com/problems/trips-and-users/

Submission Date:
2026-12-22 01:12:57

Generated automatically by LeetSync.
