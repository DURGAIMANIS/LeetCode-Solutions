# Max Consecutive Ones

Problem Number: 485

Difficulty: Easy

Language: 1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int maxcount=0;
4        int left=0;
5        int right=nums.length;
6        int count=0;
7        
8        while(left<right){
9            if(nums[left]==1){
10                count++;
11                maxcount=Math.max(maxcount,count);
12                left++;
13            }else{
14                count=0;
15                left++;
16            }
17        }
18        return maxcount;
19    }
20}

Problem URL:
https://leetcode.com/problems/max-consecutive-ones/

Submission Date:
2026-12-22 14:46:00

Generated automatically by LeetSync.
