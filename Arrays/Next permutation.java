# Next Permutation

## Approach
The goal is to find the next lexicographically greater permutation of the given array.

We use the Greedy + Two Pointer** approach.

### Algorithm
1. Find Pivot: Traverse from right to left and find the first element smaller than its next element.
2. Find Swap Index: Traverse from right to left and find the first element greater than the pivot.
3. Swap: Swap the pivot with the selected element.
4. Reverse: Reverse the suffix after the pivot to get the smallest possible arrangement.
5. If no pivot is found, reverse the entire array to obtain the smallest permutation.

## Java Code

class Solution {
    public void nextPermutation(int[] nums) {

        int gola_index = -1;

        // Step 1: Find the pivot
        for(int i = nums.length - 1; i > 0; i--){
            if(nums[i] > nums[i-1]){
                gola_index = i-1;
                break;
            }
        }

        if(gola_index != -1){

            // Step 2: Find the next greater element
            int swap_index = nums.length - 1;

            while(nums[swap_index] <= nums[gola_index]){
                swap_index--;
            }

            // Step 3: Swap pivot and next greater element
            int temp = nums[gola_index];
            nums[gola_index] = nums[swap_index];
            nums[swap_index] = temp;
        }

        // Step 4: Reverse the suffix
        int left = gola_index + 1;
        int right = nums.length - 1;

        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}

## Complexity Analysis
Time Complexity:** O(n) – Finding pivot, swapping and reversing take linear time.
Space Complexity:** O(1) – Operations are performed in-place without extra space.

## Key Concept
Finding the pivot from the right ensures that we make the smallest possible change to obtain the next greater permutation.
