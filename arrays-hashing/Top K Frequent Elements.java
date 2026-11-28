/**
 * https://leetcode.com/problems/top-k-frequent-elements/
 * 
 * Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

 

Example 1:

Input: nums = [1,1,1,2,2,3], k = 2

Output: [1,2]

Example 2:

Input: nums = [1], k = 1

Output: [1]

Example 3:

Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2

Output: [1,2]

 

Constraints:

1 <= nums.length <= 105
-104 <= nums[i] <= 104
k is in the range [1, the number of unique elements in the array].
It is guaranteed that the answer is unique.
 

Follow up: Your algorithm's time complexity must be better than O(n log n), where n is the array's size.
 */

// Code

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();
        for(int n: nums) {
            m.put(n, m.getOrDefault(n, 0) + 1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->  a[0] - b[0]);
        for(Map.Entry<Integer, Integer> e: m.entrySet()) {
            pq.offer(new int[]{e.getValue(), e.getKey()});
            if(pq.size() > k) {
                pq.poll();
            }
        }
        int[] ans = new int[pq.size()];
        int i=0;
        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            ans[i++] = curr[1];
        }
        return ans;
    }
}

// TC: O(nlogk)
// SC: O(n)