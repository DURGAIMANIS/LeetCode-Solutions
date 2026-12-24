# Intersection of Two Arrays

Problem Number: 349

Difficulty: Easy

Language: 1
2import java.util.*;
3
4class Solution {
5    public int[] intersection(int[] nums1, int[] nums2) {
6
7        HashSet<Integer> set = new HashSet<>();
8
9        for (int i = 0; i < nums1.length; i++) {
10            set.add(nums1[i]);
11        }
12
13        HashSet<Integer> result = new HashSet<>();
14
15        for (int i = 0; i < nums2.length; i++) {
16            if (set.contains(nums2[i])) {
17                result.add(nums2[i]);
18            }
19        }
20
21        int[] ans = new int[result.size()];
22
23        int i = 0;
24        for (int num : result) {
25            ans[i] = num;
26            i++;
27        }
28
29        return ans;
30    }
31}
32

Problem URL:
https://leetcode.com/problems/intersection-of-two-arrays/

Submission Date:
2026-12-24 09:12:28

Generated automatically by LeetSync.
