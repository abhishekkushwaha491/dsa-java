# Sort 0s, 1s and 2s

Problem: 
Sort an array containing only 0s, 1s, and 2s without using a built-in sorting function.

## Approach
Use the Dutch National Flag Algorithm with three pointers:

- `low`: Position for 0s
- `mid`: Current element
- `high`: Position for 2s

## Why It Works
The array is divided into four regions:

- `[0, low - 1]` → 0s
- `[low, mid - 1]` → 1s
- `[mid, high]` → Unprocessed elements
- `[high + 1, n - 1]` → 2s

Each iteration places one element in its correct region.

class Solution {
    public void sort012(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                swap(arr, low, mid);
                low++;
                mid++;
            } 
            else if (arr[mid] == 1) {
                mid++;
            } 
            else {
                swap(arr, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

 Complexity Analysis

Time Complexity: O(n)
Space Complexity: O(1)
