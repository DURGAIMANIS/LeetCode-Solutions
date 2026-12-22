# Kth Largest Element in an Array

Problem Number: 215

Difficulty: Medium

Language: 1import java.util.PriorityQueue;
2
3class Solution {
4    public int findKthLargest(int[] nums, int k) {
5
6        PriorityQueue<Integer> pq = new PriorityQueue<>();
7
8        for (int i = 0; i < nums.length; i++) {
9
10            pq.add(nums[i]);
11
12            if (pq.size() > k) {
13                pq.poll();
14            }
15        }
16
17        return pq.peek();
18    }
19}

Problem URL:
https://leetcode.com/problems/kth-largest-element-in-an-array/

Submission Date:
2026-12-22 05:45:10

Generated automatically by LeetSync.
