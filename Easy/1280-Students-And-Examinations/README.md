# Students and Examinations

Problem Number: 1280

Difficulty: Easy

Language: 1select s.student_id,s.student_name,su.subject_name,count(e.student_id) as attended_exams
2from Students s
3cross join Subjects su
4left join Examinations e on e.student_id=s.student_id and e.subject_name=su.subject_name
5
6group by s.student_id,s.student_name,su.subject_name
7order by s.student_id,su.subject_name;
8
9/*
10SELECT
11    s.student_id,
12    s.student_name,
13    su.subject_name,
14    (
15        SELECT COUNT(*)
16        FROM Examinations e
17        WHERE e.student_id = s.student_id
18          AND e.subject_name = su.subject_name
19    ) AS attended_exams
20FROM Students s
21CROSS JOIN Subjects su
22ORDER BY
23    s.student_id,
24    su.subject_name;
25
26    */

Problem URL:
https://leetcode.com/problems/students-and-examinations/

Submission Date:
2026-12-22 03:57:04

Generated automatically by LeetSync.
