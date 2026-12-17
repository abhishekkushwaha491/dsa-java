# Aggressive Cows

## Approach: Binary Search on Answer + Greedy

### Intuition

We need to place `k` cows in `n` stalls such that the **minimum distance between any two cows is maximized**.

Instead of trying every possible minimum distance, we use Binary Search on Answer.

First, sort the array so that we can place cows greedily from left to right.

### Search Space

- **Minimum Distance (`left`):** 0
- **Maximum Distance (`right`):** `arr[n-1] - arr[0]`

For every possible distance (`mid`), we check whether we can place all `k` cows while maintaining at least that distance between them.

### Greedy Strategy

1. Place the first cow in the first stall.
2. Traverse the remaining stalls.
3. Place the next cow whenever the distance from the last placed cow is at least `mid`.
4. If we successfully place all `k` cows, the distance is possible.
5. Otherwise, the distance is too large.

### Binary Search

- If the current distance is possible:
  - Store it as the answer.
  - Try a larger distance: `left = mid + 1`.
- Otherwise:
  - Try a smaller distance: `right = mid - 1`.

### Java Solution

```java
class Solution {
    public int aggressiveCows(int[] arr, int k) {

        Arrays.sort(arr);

        int left = 0;
        int right = arr[arr.length - 1] - arr[0];
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (isPossible(arr, k, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] arr, int k, int mid) {
        int cowCount = 1;
        int lastPosition = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - arr[lastPosition] >= mid) {
                cowCount++;
                lastPosition = i;

                if (cowCount == k) {
                    return true;
                }
            }
        }

        return false;
    }
}
```

### Complexity Analysis

Let `n` be the number of stalls and `D` be the difference between the maximum and minimum stall positions.

- **Time Complexity:** \(O(n\log n + n\log D)\)
  - Sorting: \(O(n\log n)\)
  - Binary Search: \(O(\log D)\)
  - Each feasibility check: \(O(n)\)

- **Space Complexity:** \(O(1)\) auxiliary space, excluding the sorting implementation's internal stack space.
