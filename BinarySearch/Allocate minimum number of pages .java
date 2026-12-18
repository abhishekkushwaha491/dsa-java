# Allocate Minimum Number of Pages

## Problem
Given an array `arr[]` representing the number of pages in each book and an integer `k` representing the number of students, allocate books to students such that:

- Each student gets at least one book.
- Each book is allocated to exactly one student.
- Books are allocated in contiguous order.
- The maximum number of pages assigned to a student is minimized.

Return the minimum possible maximum number of pages. Return `-1` if allocation is not possible.

## Approach: Binary Search on Answer + Greedy

Instead of directly finding the allocation, binary search on the possible maximum number of pages.

**Search Space:**
- `low = max(arr)` because every student must receive at least one book.
- `high = sum(arr)` because one student could receive all books.

**Feasibility Check (`isPossible`):**

Use a greedy approach to allocate books:

1. Start with one student.
2. Allocate books in order while the total pages don't exceed `maxPages`.
3. If adding a book exceeds the limit, assign it to the next student.
4. If the required number of students exceeds `k`, return `false`.
5. Otherwise, return `true`.

**Binary Search:**
- If allocation is possible, try a smaller maximum.
- If allocation is impossible, increase the maximum.

## Java Solution

```java
class Solution {
    public int findPages(int[] arr, int k) {

        if (arr.length < k) {
            return -1;
        }

        long left = max(arr);
        long right = sum(arr);
        long ans = -1;

        while (left <= right) {
            long mid = left + (right - left) / 2;

            if (isPossible(arr, k, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return (int) ans;
    }

    public boolean isPossible(int[] arr, int k, long maxPages) {

        long pages = 0;
        int studentCount = 1;

        for (int i = 0; i < arr.length; i++) {

            if (pages + arr[i] <= maxPages) {
                pages += arr[i];
            } else {
                studentCount++;

                if (studentCount > k) {
                    return false;
                }

                pages = arr[i];
            }
        }

        return true;
    }

    public long max(int[] arr) {
        long max = arr[0];

        for (int num : arr) {
            max = Math.max(max, num);
        }

        return max;
    }

    public long sum(int[] arr) {
        long sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(N * log(S - M + 1))`
  - `N` = number of books.
  - `S` = sum of all pages.
  - `M` = maximum pages in a single book.
  - Each feasibility check takes `O(N)`.

- **Space Complexity:** `O(1)` — only constant extra space is used.

## Important Points

- This problem uses Binary Search on Answer.
- Greedy allocation is used to check feasibility.
- The search space is monotonic.
- Use `long` for page calculations to prevent integer overflow.
- If allocation is possible with `mid` pages, search for a smaller answer.
