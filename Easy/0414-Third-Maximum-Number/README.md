# Third Maximum Number

Problem Number: 414

Difficulty: Easy

Language: 1
2import java.util.Arrays;
3
4class Solution {
5    public int thirdMax(int[] nums) {
6        Arrays.sort(nums);
7        int count = 1;
8        int max = nums[nums.length - 1];
9        int previous = max;
10        for (int i = nums.length - 2; i >= 0; i--) {
11            if (nums[i] != previous) {
12                count++;
13                previous = nums[i];
14                if (count==3) {
15                    return nums[i];
16                }
17            }
18        }
19
20        return max;
21    }
22}
23

Problem URL:
https://leetcode.com/problems/third-maximum-number/

Submission Date:
2026-12-22 05:14:21

Generated automatically by LeetSync.
