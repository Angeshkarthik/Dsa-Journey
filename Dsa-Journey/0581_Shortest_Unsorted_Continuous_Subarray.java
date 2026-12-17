/*
 * Problem: 0581 - Shortest Unsorted Continuous Subarray
 * Difficulty: Medium
 * URL: https://leetcode.com/problems/shortest-unsorted-continuous-subarray/
 * 
 * Description:
 * Given an integer array nums, you need to find one continuous subarray such that if you only sort this subarray in non-decreasing order, then the whole array will be sorted in non-decreasing order.
 * 
 * Return the shortest such subarray and output its length.
 * 
 *  
 * Example 1:
 * 
 * Input: nums = [2,6,4,8,10,9,15]
 * Output: 5
 * Explanation: You need to sort [6, 4, 8, 10, 9] in ascending order to make the whole array sorted in ascending order.
 * 
 * 
 * Example 2:
 * 
 * Input: nums = [1,2,3,4]
 * Output: 0
 * 
 * 
 * Example 3:
 * 
 * Input: nums = [1]
 * Output: 0
 * 
 * 
 *  
 * Constraints:
 * 
 * 
 * 	1 <= nums.length <= 104
 * 	-105 <= nums[i] <= 105
 * 
 * 
 *  
 * Follow up: Can you solve it in O(n) time complexity?
 * 
 * Sample Test Case:
 *   [2,6,4,8,10,9,15]
 */

class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int maxSeen = Integer.MIN_VALUE;
        int minSeen = Integer.MAX_VALUE;
        int start = -1, end = -1;
        for(int left=0; left<n; left++) {
            if (nums[left] < maxSeen) {
                end = left;
            }
            maxSeen = Math.max(maxSeen, nums[left]);
        }
        for(int right = n-1; right>=0; right--) {
            if(nums[right] > minSeen) {
                start = right;
            }
            minSeen = Math.min(minSeen, nums[right]);
        }
        return start != -1 ? end - start + 1 : 0;
    }
}