
/*
 * Problem: Rearrange Array Elements by Sign
 *
 * Approach:
 * 1. Create a new array to store the rearranged elements.
 * 2. Positive numbers are placed at even indices.
 * 3. Negative numbers are placed at odd indices.
 * 4. Maintain two pointers:
 *    - positive: next even index
 *    - negative: next odd index
 * 5. Move each pointer by 2 after placing an element.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] rearrangeArray(int[] nums) {

        int[] arr = new int[nums.length];

        int positive = 0; // Even indices
        int negative = 1; // Odd indices

        for (int num : nums) {

            if (num > 0) {
                arr[positive] = num;
                positive += 2;
            } else {
                arr[negative] = num;
                negative += 2;
            }
        }

        return arr;
    }
}
