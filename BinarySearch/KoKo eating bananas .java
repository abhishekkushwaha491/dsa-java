## Koko Eating Bananas – Binary Search

### Approach: Binary Search on Answer

**Intuition:**

We need to find the minimum eating speed `k` such that Koko can finish all banana piles within `h` hours.

Instead of checking every possible speed, we use Binary Search on the answer because if a particular speed is sufficient, every greater speed will also be sufficient.

**Algorithm:**

1. Initialize the search space:
   - `left = 1` (minimum possible eating speed).
   - `right = max(piles)` (maximum possible eating speed).
2. Calculate `mid` as the current eating speed.
3. Calculate the total hours required to finish all piles at speed `mid`.
   - Hours for each pile = `ceil(pile / mid)`.
4. If total hours are less than or equal to `h`:
   - The current speed is sufficient.
   - Try a smaller speed by updating `right = mid`.
5. Otherwise:
   - The speed is insufficient.
   - Increase the speed by updating `left = mid + 1`.
6. When `left == right`, return `left` as the minimum eating speed.

### Java Code

```java
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = max(piles);

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (eatable(piles, mid, h)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public int max(int[] nums) {
        int maxRes = 1;

        for (int num : nums) {
            maxRes = Math.max(maxRes, num);
        }

        return maxRes;
    }

    public boolean eatable(int[] nums, int speed, int h) {
        long actualHour = 0;

        for (int num : nums) {
            actualHour += num / speed;

            if (num % speed != 0) {
                actualHour++;
            }

            if (actualHour > h) {
                return false;
            }
        }

        return actualHour <= h;
    }
}
```

### Complexity Analysis

Let:
- `n` = Number of banana piles.
- `m` = Maximum number of bananas in a pile.

- **Time Complexity:** \(O(n \log m)\)
  - Finding maximum: \(O(n)\).
  - Binary Search: \(O(\log m)\).
  - Each feasibility check: \(O(n)\).

- **Space Complexity:** \(O(1)\) — only constant extra space is used.

### Key Learning

This problem demonstrates **Binary Search on Answer**.

Whenever a problem asks for a minimum or maximum value and the feasibility of a solution follows a monotonic pattern, consider Binary Search on Answer.
