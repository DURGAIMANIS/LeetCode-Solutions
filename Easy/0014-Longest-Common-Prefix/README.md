# Longest Common Prefix

Problem Number: 14

Difficulty: Easy

Language: 1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        String prefix=strs[0];
4        // Time Complexity: O(n * m)
5        // n -> number of strings
6        // m -> length of the strings
7        // Space Complexity: O(1)
8
9        for(int i=1;i<strs.length;i++){
10            while(!strs[i].startsWith(prefix)){
11                prefix=prefix.substring(0,prefix.length()-1);
12            }
13        }
14        return prefix;
15    }
16}

Problem URL:
https://leetcode.com/problems/longest-common-prefix/

Submission Date:
2026-12-23 09:05:19

Generated automatically by LeetSync.
