/**
 * https://leetcode.com/problems/maximum-average-subarray-i/description/
 * 
 * You are given an integer array nums consisting of n elements, and an integer k.

Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.

 

Example 1:

Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
Example 2:

Input: nums = [5], k = 1
Output: 5.00000
 

Constraints:

n == nums.length
1 <= k <= n <= 105
-104 <= nums[i] <= 104
 */

// Code

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0, r = k, n = nums.length;
        int sum = 0;
        while(l<k) {
            sum += nums[l++];
        }
        int ans = sum;
        l = 0;
        while(r<n) {
            sum = (sum - nums[l++]) + nums[r++];
            ans = Math.max(ans, sum);
            System.out.println(sum + " " + ans);
        }
        return (double)ans/k;
    }
}

// TC: O(n)
// SC: O(1)