# Running Sum of 1d Array

Problem Number: 1480

Difficulty: Easy

Language: 1class Solution {
2    public int[] runningSum(int[] nums) {
3        int sum=0;
4        for(int i=0;i<nums.length;i++){
5            sum+=nums[i];
6            nums[i]=sum;
7        }
8        return nums;
9    }
10}

Problem URL:
https://leetcode.com/problems/running-sum-of-1d-array/

Submission Date:
2026-12-22 06:44:42

Generated automatically by LeetSync.
