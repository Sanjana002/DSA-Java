/**
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * 
 * Given a string s, find the length of the longest substring without duplicate characters.

 

Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 

Constraints:

0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces.
 */

// Code

class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> m = new HashMap<>();
        char[] chars = s.toCharArray();
        int cnt = 0, maxLen = 0, j = 0;
        for(int i=0; i<chars.length; i++) {
            char c = chars[i];
            if(m.containsKey(c)) {
                j = Math.max(j, m.get(c) + 1);
            }
            m.put(c, i);
            cnt = i-j+1;
            maxLen = Math.max(maxLen, cnt);
        }
        return maxLen;
    }
}

// TC: O(n)
// SC: O(n)