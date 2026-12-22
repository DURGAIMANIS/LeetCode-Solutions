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

Problem URL:
https://leetcode.com/problems/students-and-examinations/

Submission Date:
2026-12-22 03:49:45

Generated automatically by LeetSync.
