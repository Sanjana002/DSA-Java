/**
 * https://leetcode.com/problems/subarray-sum-equals-k/description/
 * Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.

A subarray is a contiguous non-empty sequence of elements within an array.

 

Example 1:

Input: nums = [1,1,1], k = 2
Output: 2
Example 2:

Input: nums = [1,2,3], k = 3
Output: 2
 

Constraints:

1 <= nums.length <= 2 * 104
-1000 <= nums[i] <= 1000
-107 <= k <= 107
 */

// Code - Prefix Sum + HashMap
// Use two pointer approach if array contains only positive elements

class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0, sum = 0, n = nums.length;
        HashMap<Integer, Integer> m = new HashMap<>();
        for(int num : nums) {
            sum += num;
            if(sum == k) count++;
            if(m.containsKey(sum - k)) {
                count += m.get(sum - k);
            }
            m.put(sum, m.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}

// TC: O(n)
// SC: O(n)