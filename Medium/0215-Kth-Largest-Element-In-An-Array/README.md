# Kth Largest Element in an Array

Problem Number: 215

Difficulty: Medium

Language: 1
2import java.util.Arrays;
3
4class Solution {
5    public int findKthLargest(int[] nums, int k) {
6        Arrays.sort(nums);
7        return nums[nums.length - k];
8    }
9}
10

Problem URL:
https://leetcode.com/problems/kth-largest-element-in-an-array/

Submission Date:
2026-12-22 05:37:41

Generated automatically by LeetSync.
