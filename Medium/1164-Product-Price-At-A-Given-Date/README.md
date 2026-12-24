# Product Price at a Given Date

Problem Number: 1164

Difficulty: Medium

Language: 1SELECT product_id, new_price AS price
2FROM Products
3WHERE (product_id, change_date) IN (
4    SELECT product_id, MAX(change_date)
5    FROM Products
6    WHERE change_date <= '2019-08-16'
7    GROUP BY product_id
8)
9
10UNION
11
12SELECT product_id, 10 AS price
13FROM Products
14GROUP BY product_id
15HAVING MIN(change_date) > '2019-08-16';

Problem URL:
https://leetcode.com/problems/product-price-at-a-given-date/

Submission Date:
2026-12-24 06:47:01

Generated automatically by LeetSync.
