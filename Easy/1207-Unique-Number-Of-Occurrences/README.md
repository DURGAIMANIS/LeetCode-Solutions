# Unique Number of Occurrences

Problem Number: 1207

Difficulty: Easy

Language: public boolean uniqueOccurrences(int[] arr) {
    return Arrays.stream(arr).distinct().count() != arr.length;  
}

Problem URL:
https://leetcode.com/problems/unique-number-of-occurrences/

Submission Date:
2026-12-22 14:14:13

Generated automatically by LeetSync.
