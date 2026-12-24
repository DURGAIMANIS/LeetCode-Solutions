# Replace Elements with Greatest Element on Right Side

Problem Number: 1299

Difficulty: Easy

Language: 1class Solution {
2    public int[] replaceElements(int[] arr) {
3        for (int i = 0; i < arr.length; i++) {
4            int max = -1;
5            for (int j = i + 1; j < arr.length; j++) {
6                if (arr[j] > max) {
7                    max = arr[j];
8                }
9            }
10            arr[i] = max;
11        }
12        return arr;
13    }
14}

Problem URL:
https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/

Submission Date:
2026-12-24 07:00:06

Generated automatically by LeetSync.
