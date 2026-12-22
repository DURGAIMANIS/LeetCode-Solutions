# Rotate Array

Problem Number: 189

Difficulty: Medium

Language: 1class Solution {
2
3    public void rotate(int[] nums, int k) {
4        int n = nums.length;
5        k = k % n;
6
7        reverse(nums, 0, n - 1);
8        reverse(nums, 0, k - 1);
9        reverse(nums, k, n - 1);
10    }
11
12    public void reverse(int[] nums, int left, int right) {
13        while (left < right) {
14            int temp = nums[left];
15            nums[left] = nums[right];
16            nums[right] = temp;
17
18            left++;
19            right--;
20        }
21    }
22}

Problem URL:
https://leetcode.com/problems/rotate-array/

Submission Date:
2026-12-22 14:37:00

Generated automatically by LeetSync.
