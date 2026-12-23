# Check if the Sentence Is Pangram

Problem Number: 1832

Difficulty: Easy

Language: 1class Solution {
2    public boolean checkIfPangram(String sentence) {
3        HashSet<Character> set = new HashSet<>();
4        for (int i = 0; i < sentence.length(); i++) {
5            set.add(sentence.charAt(i));
6        }
7        return set.size() == 26;
8    }
9}

Problem URL:
https://leetcode.com/problems/check-if-the-sentence-is-pangram/

Submission Date:
2026-12-23 09:11:43

Generated automatically by LeetSync.
