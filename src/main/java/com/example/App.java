package com.example;

import java.util.HashMap;
import java.util.Map;

public class App {

    public static void main(String[] args) {
        String input = "abcabcbb";

        Solution sol = new Solution();
        int result = sol.lengthOfLongestSubstring(input);

        System.out.println("Longest substring length: " + result);
    }
}

// Separate class
class Solution {

    public int lengthOfLongestSubstring(String s) {

        // Edge case (optional but good practice)
        if (s == null || s.length() == 0) {
            return 0;
        }

        Map<Character, Integer> charMap = new HashMap<>();
        int maxLength = 0;
        int start = 0;

        for (int end = 0; end < s.length(); end++) {
            char currentChar = s.charAt(end);

            if (charMap.containsKey(currentChar) && charMap.get(currentChar) >= start) {
                start = charMap.get(currentChar) + 1;
            }

            charMap.put(currentChar, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }
}