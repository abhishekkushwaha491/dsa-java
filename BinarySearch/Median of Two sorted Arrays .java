# 4. Median of Two Sorted Arrays

4. Median of Two Sorted Arrays

## Approach 1: Two Pointer (Merge-Based)

### Approach
- Use two pointers to traverse both sorted arrays.
- Compare elements and simulate the merging process without creating an extra array.
- Maintain a counter `k` to track the merged position.
- Store only the two middle elements required to calculate the median.

### Method
1. Calculate the total size of both arrays.
2. Find the two middle indices:
   - `idx1 = (size / 2) - 1`
   - `idx2 = size / 2`
3. Traverse both arrays using two pointers.
4. Store elements when the counter matches either middle index.
5. Handle the remaining elements of both arrays.
6. If the total size is odd, return the middle element; otherwise, return the average of both middle elements.

### Java Code
```java
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int size = nums1.length + nums2.length;

        int idx1 = (size / 2) - 1;
        int idx2 = size / 2;

        int element1 = -1;
        int element2 = -1;

        int i = 0, j = 0, k = 0;

        while (i < nums1.length && j < nums2.length) {
            int element;

            if (nums1[i] <= nums2[j]) {
                element = nums1[i++];
            } else {
                element = nums2[j++];
            }

            if (k == idx1) element1 = element;
            if (k == idx2) element2 = element;

            k++;
        }

        while (i < nums1.length) {
            if (k == idx1) element1 = nums1[i];
            if (k == idx2) element2 = nums1[i];

            i++;
            k++;
        }

        while (j < nums2.length) {
            if (k == idx1) element1 = nums2[j];
            if (k == idx2) element2 = nums2[j];

            j++;
            k++;
        }

        if (size % 2 == 1) return element2;

        return ((double) element1 + element2) / 2.0;
    }
}
```

### Complexity Analysis
- **Time Complexity:** O(n + m)
- **Space Complexity:** O(1)

### Important Points
- Both arrays must be sorted.
- No extra merged array is required.
- Two pointers simulate the merge process.
- Only the two middle elements are stored.
- This approach is better than creating a separate merged array.

---

## Approach 2: Binary Search on Partition (Optimal)

### Approach
- Apply binary search on the smaller array.
- Divide both arrays into two halves using partition positions.
- Find a partition where every element in the left half is smaller than or equal to every element in the right half.
- Calculate the median using the boundary elements of both halves.

### Method
1. Ensure the first array is smaller. Swap arrays using recursion if necessary.
2. Apply binary search on the smaller array.
3. Calculate partition positions:
   - `Px = left + (right - left) / 2`
   - `Py = (m + n + 1) / 2 - Px`
4. Find four boundary elements:
   - `x1`: Left element of nums1.
   - `x2`: Left element of nums2.
   - `x3`: Right element of nums1.
   - `x4`: Right element of nums2.
5. Handle boundary conditions using `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.
6. Check the valid partition condition:
   `x1 <= x4 && x2 <= x3`
7. If valid:
   - Odd size: Return `max(x1, x2)`.
   - Even size: Return the average of `max(x1, x2)` and `min(x3, x4)`.
8. Otherwise, adjust the binary search boundaries.

### Java Code
```java
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int left = 0;
        int right = m;

        while (left <= right) {
            int Px = left + (right - left) / 2;
            int Py = (m + n + 1) / 2 - Px;

            int x1 = (Px == 0) ?
                    Integer.MIN_VALUE : nums1[Px - 1];

            int x2 = (Py == 0) ?
                    Integer.MIN_VALUE : nums2[Py - 1];

            int x3 = (Px == m) ?
                    Integer.MAX_VALUE : nums1[Px];

            int x4 = (Py == n) ?
                    Integer.MAX_VALUE : nums2[Py];

            if (x1 <= x4 && x2 <= x3) {
                if ((m + n) % 2 == 1) {
                    return Math.max(x1, x2);
                }

                return ((double) Math.max(x1, x2)
                        + Math.min(x3, x4)) / 2.0;
            }

            if (x1 > x4) {
                right = Px - 1;
            } else {
                left = Px + 1;
            }
        }

        return -1;
    }
}
```

### Complexity Analysis
- **Time Complexity:** O(log(min(n, m)))
- **Space Complexity:** O(1) auxiliary space.

### Important Points
- Always apply binary search on the smaller array.
- `Px` and `Py` represent partition positions.
- Adding `1` in `(m + n + 1) / 2` ensures the left half gets one extra element for odd-sized arrays.
- `Integer.MIN_VALUE` handles empty left partitions.
- `Integer.MAX_VALUE` handles empty right partitions.
- Valid partition condition: `x1 <= x4 && x2 <= x3`.
- Cast to `double` before addition to avoid integer overflow.

---

**Key Takeaway:** Two-pointer approach simulates merging, whereas binary search finds the correct partition directly without traversing all elements. The partition-based approach is optimal.
