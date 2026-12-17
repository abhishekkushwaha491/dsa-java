# 1011. Capacity To Ship Packages Within D Days

## Approach: Binary Search on Answer

### Intuition
We need to find the minimum ship capacity required to deliver all packages within `days`.

Instead of checking every possible capacity, we use **Binary Search on Answer**.

- **Minimum Capacity (`low`):** Maximum weight of a single package, because the ship must carry every package.
- **Maximum Capacity (`high`):** Sum of all package weights, because the ship can deliver everything in one day.

For each capacity (`mid`), we check whether all packages can be shipped within the given number of days.

### Algorithm
1. Initialize `low` with the maximum package weight.
2. Initialize `high` with the sum of all package weights.
3. Calculate `mid = low + (high - low) / 2`.
4. If shipping is possible within the given days:
   - Store `mid` as the answer.
   - Search for a smaller capacity by updating `high = mid`.
5. Otherwise, increase the capacity by updating `low = mid + 1`.
6. Return the minimum valid capacity.

### Java Solution

```java
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = maxWeight(weights);
        int high = sumOfAllWeight(weights);
        int result = high;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (isPossible(weights, days, mid)) {
                high = mid;
                result = mid;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    public boolean isPossible(int[] nums, int days, int mid) {
        int count = 1;
        int sum = 0;

        for (int num : nums) {
            sum += num;

            if (sum > mid) {
                count++;
                sum = num;
            }
        }

        return count <= days;
    }

    public int maxWeight(int[] nums) {
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        return max;
    }

    public int sumOfAllWeight(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        return sum;
    }
}
```

### Complexity Analysis

Let `n` be the number of packages and `S` be the sum of all package weights.

- **Time Complexity:** \(O(n \times \log(S))\)
  - Finding maximum and sum: \(O(n)\)
  - Binary Search: \(O(\log(S))\)
  - Each feasibility check: \(O(n)\)

- **Space Complexity:** \(O(1)\), as we use only a constant amount of extra space.

### Key Concept
**Binary Search on Answer:** When a capacity is sufficient, every larger capacity is also sufficient. This monotonic property allows us to apply binary search to find the minimum valid capacity.
