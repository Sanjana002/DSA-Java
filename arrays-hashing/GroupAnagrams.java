/**
 * https://leetcode.com/problems/group-anagrams/description/
 * Given an array of strings strs, group the anagrams together. You can return the answer in any order.

 

Example 1:

Input: strs = ["eat","tea","tan","ate","nat","bat"]

Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Explanation:

There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
Example 2:

Input: strs = [""]

Output: [[""]]

Example 3:

Input: strs = ["a"]

Output: [["a"]]

 

Constraints:

1 <= strs.length <= 104
0 <= strs[i].length <= 100
strs[i] consists of lowercase English letters.
 */

// Code

// Approach 1: Using sorting

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for(String s: strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String ss = new String(chars);
            if(!m.containsKey(ss)) {
                m.put(ss, new ArrayList<>());
                
            }
            m.get(ss).add(s);
        }
        return new ArrayList<>(m.values());
    }
}

// TC: O(m*nlogn)
// SC: O(mn)

// -------------------------------------------------------------------------------------------------------------

// Approach 2: Using frequency array

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for(String s: strs) {
            char[] chars = s.toCharArray();
            int[] freq = new int[26];
            for(char c : chars) freq[c - 'a']++;
            String ss = Arrays.toString(freq);
            if(!m.containsKey(ss)) {
                m.put(ss, new ArrayList<>());
            }
            m.get(ss).add(s);
        }
        return new ArrayList<>(m.values());
    }
}

// TC: O(mn)
// SC: O(mn)