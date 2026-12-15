# Single Element in a Sorted Array

Problem: Given a sorted array where every element appears exactly twice except one element, find the single element.

## Approach: Binary Search (Parity-Based)

### Thinking Process
- Every element before the single element appears in pairs at even-odd indices.
- Every element after the single element appears in pairs at odd-even indices.
- We use binary search to identify which half contains the single element.
- Instead of checking the parity of `mid`, we check the parity of the number of elements on the right side (`right - mid`).

### Algorithm
1. Initialize `left = 0` and `right = n - 1`.
2. Calculate `mid = left + (right - left) / 2`.
3. Check whether `(right - mid)` is even.
4. Compare `nums[mid]` with `nums[mid + 1]`:
   - If equal:
     - If the right-side count is even, move `left = mid + 2`.
     - Otherwise, move `right = mid - 1`.
   - If not equal:
     - If the right-side count is even, move `right = mid`.
     - Otherwise, move `left = mid + 1`.
5. When `left == right`, return `nums[left]`.

## Java Solution

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            boolean isEven = (right - mid) % 2 == 0;

            if (nums[mid] == nums[mid + 1]) {
                if (isEven) {
                    left = mid + 2;
                } else {
                    right = mid - 1;
                }
            } else {
                if (isEven) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
        }

        return nums[left];
    }
}

## Complexity Analysis

Time Complexity: O(log N) — Binary search reduces the search space by approximately half in every iteration.
Space Complexity: O(1) — Only a constant number of extra variables are used.
