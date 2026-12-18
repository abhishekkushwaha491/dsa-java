# Split Array Largest Sum

## Problem
Given an integer array `nums` and an integer `k`, split the array into `k` non-empty contiguous subarrays such that the largest sum among these subarrays is minimized.

Return the minimized largest subarray sum.

## Approach: Binary Search on Answer + Greedy

Instead of generating all possible partitions, binary search on the maximum allowed subarray sum.

**Search Space:**
- `low = max(nums)` because every element must belong to some subarray.
- `high = sum(nums)` because the entire array could be treated as one subarray.

**Feasibility Check (`isPossible`):**

Use a greedy approach:

1. Start with one subarray.
2. Add elements while the current sum doesn't exceed `mid`.
3. If adding an element exceeds `mid`, create a new subarray.
4. If the number of subarrays exceeds `k`, return `false`.
5. Otherwise, return `true`.

**Binary Search:**
- If splitting is possible, try a smaller maximum sum.
- If splitting is impossible, increase the maximum sum.

## Java Solution

```java
class Solution {
    public int splitArray(int[] nums, int k) {
        int left = max(nums);
        int right = sum(nums);
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (isPossible(nums, k, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] nums, int k, int mid) {
        int sum = 0;
        int count = 1;

        for (int i = 0; i < nums.length; i++) {
            if (sum + nums[i] <= mid) {
                sum += nums[i];
            } else {
                count++;

                if (count > k || nums[i] > mid) {
                    return false;
                } else {
                    sum = nums[i];
                }
            }
        }

        return true;
    }

    public int sum(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        return sum;
    }

    public int max(int[] nums) {
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        return max;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N * log(S - M + 1))`
  - `N` = number of elements.
  - `S` = sum of all elements.
  - `M` = maximum element.
  - Each feasibility check takes `O(N)`.

- **Space Complexity:** `O(1)` — constant extra space.

## Important Points

- Uses Binary Search on Answer.
- Greedy approach checks whether a maximum sum is feasible.
- The search space is monotonic.
- If a maximum sum is feasible, every larger sum is also feasible.
- This problem follows the same pattern as Allocate Minimum Number of Pages and Painter's Partition.
