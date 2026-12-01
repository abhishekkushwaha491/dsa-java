# Maximum Subarray — Kadane's Algorithm

## Approach
--> Initialize `currSum` and `maxSum` with the first element.
--> Traverse the array from index `1`.
--> At each index, decide whether to:
  - Start a new subarray from the current element.
  - Extend the previous subarray.
--> Update `maxSum` whenever a larger sum is found.

## Java Solution

class Solution {
    public int maxSubArray(int[] nums) {

        // Initialize current and maximum sum
        int currSum = nums[0];
        int maxSum = nums[0];

        // Apply Kadane's Algorithm
        for (int i = 1; i < nums.length; i++) {

            // Choose between starting new or extending subarray
            currSum = Math.max(nums[i], currSum + nums[i]);

            // Update maximum subarray sum
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }
}

Complexity Analysis
- Time Complexity: O(n) — Traverse the array once.
- Space Complexity: O(1) — Use constant extra space.

## Key Concept
At every index, maintain the maximum subarray sum ending at that index. If the previous sum becomes harmful, start a new subarray.
