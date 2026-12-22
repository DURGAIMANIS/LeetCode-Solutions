# Contains Duplicate

Problem Number: 217

Difficulty: Easy

Language: 1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set=new HashSet<>();
4        // Time Complexity: O(n)
5        // Space Complexity: O(n)  because hashmap store n elements, so n space requires
6        for(int i=0;i<nums.length;i++){
7            if(set.contains(nums[i])){//true
8                return true;
9            }
10            set.add(nums[i]);
11        }
12        return false;
13    }
14}

Problem URL:
https://leetcode.com/problems/contains-duplicate/

Submission Date:
2026-12-22 05:45:29

Generated automatically by LeetSync.
