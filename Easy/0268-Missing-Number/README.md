# Missing Number

Problem Number: 268

Difficulty: Easy

Language: 1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int total=n * (n+1) / 2;
5        int sum=0;
6
7        for(int i=0;i<n;i++){
8            sum+=nums[i];
9        }
10
11        return total-sum;
12    }
13}

Problem URL:
https://leetcode.com/problems/missing-number/

Submission Date:
2026-12-22 14:19:55

Generated automatically by LeetSync.
