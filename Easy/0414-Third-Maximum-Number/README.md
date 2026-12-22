# Third Maximum Number

Problem Number: 414

Difficulty: Easy

Language: 1class Solution {
2    public int thirdMax(int[] nums) {
3       long first=Long.MIN_VALUE;
4       long second=Long.MIN_VALUE;
5       long third=Long.MIN_VALUE;
6       for(int i=0;i<nums.length;i++){
7        //removing dubplicates
8        if(nums[i]==first||nums[i]==second||nums[i]==third){
9            continue;
10        }
11
12        if(nums[i]>first){
13            third=second;
14            second=first;
15            first=nums[i];
16        }
17        else if(nums[i]>second){
18            third=second;
19            second=nums[i];
20        }else if(nums[i]>third){
21            third=nums[i];
22        }
23       }
24
25       if(third==Long.MIN_VALUE){
26        return (int) first;
27       }
28       return (int)third;
29    }
30}

Problem URL:
https://leetcode.com/problems/third-maximum-number/

Submission Date:
2026-12-22 05:12:49

Generated automatically by LeetSync.
