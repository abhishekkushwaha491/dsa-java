
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        // Sort the array to apply the Two Pointer approach
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 3; i++) {

            // Skip duplicate elements for the first pointer
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < nums.length - 2;) {

                int left = j + 1;
                int right = nums.length - 1;

                // Apply Two Pointer approach
                while (left < right) {

                    // Use long to prevent integer overflow
                    long sum = (long) nums[i] + nums[j]
                             + nums[left] + nums[right];

                    if (sum == target) {

                        // Store the valid quadruplet
                        result.add(List.of(
                            nums[i], nums[j], nums[left], nums[right]
                        ));

                        left++;
                        right--;

                        // Skip duplicate left elements
                        while (left < right &&
                               nums[left] == nums[left - 1]) {
                            left++;
                        }

                        // Skip duplicate right elements
                        while (left < right &&
                               nums[right] == nums[right + 1]) {
                            right--;
                        }
                    }
                    else if (sum > target) {
                        right--;
                    }
                    else {
                        left++;
                    }
                }

                // Move the second pointer
                j++;

                // Skip duplicate second pointer elements
                while (j < nums.length - 2 &&
                       nums[j] == nums[j - 1]) {
                    j++;
                }
            }
        }

        return result;
    }
}

/*
Approach:
1. Sort the array.
2. Fix two elements using nested loops.
3. Find remaining two elements using Two Pointers.
4. Skip duplicates to avoid repeated quadruplets.

Time Complexity: O(n^3)
Space Complexity: O(1) auxiliary space
                 (excluding sorting and output storage)
*/
