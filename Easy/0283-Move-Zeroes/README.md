# Move Zeroes

Problem Number: 283

Difficulty: Easy

Language: 1class Solution {
2    public void moveZeroes(int[] nums) {
3        int left=0;
4        int i=0;
5        // Time Complexity: O(n)
6        // Space Complexity: O(1)
7        while(left<=nums.length-1){
8            if(nums[left]!=0){
9                int temp=nums[i];
10                nums[i]=nums[left];
11                nums[left]=temp;
12                i++;
13            }
14            left++;
15        }
16    }
17}

Problem URL:
https://leetcode.com/problems/move-zeroes/

Submission Date:
2026-12-22 14:32:17

Generated automatically by LeetSync.
