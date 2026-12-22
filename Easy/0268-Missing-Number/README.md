# Missing Number

Problem Number: 268

Difficulty: Easy

Language: 1class Solution {
2    public int missingNumber(int[] nums) {
3        int xor=0;
4        for(int i=0;i<nums.length;i++){
5            xor=xor ^ nums[i] ^ i;
6        }
7        return xor ^ nums.length;
8    }
9}

Problem URL:
https://leetcode.com/problems/missing-number/

Submission Date:
2026-12-22 14:29:23

Generated automatically by LeetSync.
