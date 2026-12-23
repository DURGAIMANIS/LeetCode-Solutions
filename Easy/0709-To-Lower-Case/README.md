# To Lower Case

Problem Number: 709

Difficulty: Easy

Language:     for(int i = 0; i < ch.length; i++) {
        if(ch[i] >= 'A' && ch[i] <= 'Z')
            ch[i] = (char)(ch[i]+32);
    }
    return new String(ch);//or we can write here. s = new String(ch); means we are char Array converting into String bcuz we hava to return String
}

Problem URL:
https://leetcode.com/problems/to-lower-case/

Submission Date:
2026-12-23 02:37:14

Generated automatically by LeetSync.
