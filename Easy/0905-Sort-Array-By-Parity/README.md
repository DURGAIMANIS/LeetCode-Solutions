# Sort Array By Parity

Problem Number: 905

Difficulty: Easy

Language: 1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3        int left=0;
4        int right=nums.length-1;
5        while(left<right){
6            if(nums[left]%2!=0){
7                int temp=nums[right];
8                nums[right]=nums[left];
9                nums[left]=temp;
10                right--;
11            }
12            else{
13                left++;
14            }
15        }
16        return nums;
17    }
18}

Problem URL:
https://leetcode.com/problems/sort-array-by-parity/

Submission Date:
2026-12-22 06:52:02

Generated automatically by LeetSync.
