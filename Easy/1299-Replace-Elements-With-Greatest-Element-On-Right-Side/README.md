# Replace Elements with Greatest Element on Right Side

Problem Number: 1299

Difficulty: Easy

Language: 1class Solution {
2    public int[] replaceElements(int[] arr) {
3        int max = -1;
4        for (int i = arr.length - 1; i >= 0; i--) {
5            int current = arr[i];
6            arr[i] = max;
7            if (current > max) {
8                max = current;
9            }
10        }
11        return arr;
12    }
13}

Problem URL:
https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/

Submission Date:
2026-12-24 06:58:59

Generated automatically by LeetSync.
