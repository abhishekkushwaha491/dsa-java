
import java.util.*;

class Solution {

    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Sort the array to use the two-pointer technique
        Arrays.sort(nums);

        // Step 2: Fix one element and find the other two elements
        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate starting elements to avoid duplicate triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // If the current element is positive,
            // no three elements can sum to zero
            if (nums[i] > 0) {
                break;
            }

            // We need two numbers whose sum equals -nums[i]
            int target = -nums[i];

            // Find the remaining two numbers using two pointers
            twoSum(target, nums, i + 1, nums.length - 1, result);
        }

        return result;
    }

    // Finds two numbers whose sum equals the target
    public void twoSum(int target, int[] nums,
                       int left, int right,
                       List<List<Integer>> result) {

        while (left < right) {

            int sum = nums[left] + nums[right];

            if (sum == target) {

                // Found a valid triplet
                result.add(List.of(
                    nums[left], nums[right], -target
                ));

                // Move both pointers after finding a valid pair
                left++;
                right--;

                // Skip duplicate left elements
                while (left < right && nums[left] == nums[left - 1]) {
                    left++;
                }

                // Skip duplicate right elements
                while (left < right && nums[right] == nums[right + 1]) {
                    right--;
                }
            }

            // Sum is greater than target, decrease the sum
            else if (sum > target) {
                right--;
            }

            // Sum is smaller than target, increase the sum
            else {
                left++;
            }
        }
    }
}

/*
Approach:
1. Sort the array.
2. Fix one element using a loop.
3. Calculate the target as -nums[i].
4. Use two pointers to find the remaining two elements.
5. Skip duplicate elements to avoid duplicate triplets.

Time Complexity:
O(n log n) - Sorting
O(n^2)     - Finding triplets

Overall: O(n^2)

Space Complexity:
O(1) auxiliary space, excluding sorting implementation details
and the output list.
*/
