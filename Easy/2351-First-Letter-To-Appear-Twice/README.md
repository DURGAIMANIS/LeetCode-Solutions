# First Letter to Appear Twice

Problem Number: 2351

Difficulty: Easy

Language: 1class Solution {
2    public char repeatedCharacter(String s) {
3        int freq[]=new int[26];
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            if(freq[ch-'a']==1){
7                return ch;
8            }
9            freq[ch-'a']++;
10        }
11        return ' ';
12    }
13}

Problem URL:
https://leetcode.com/problems/first-letter-to-appear-twice/

Submission Date:
2026-12-23 15:11:01

Generated automatically by LeetSync.
