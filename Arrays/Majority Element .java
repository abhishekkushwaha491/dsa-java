
class Solution {
    public int majorityElement(int[] nums) {

        // Step 1: Find the majority candidate using Boyer-Moore Voting Algorithm
        int count = 0;
        int el = 0;

        for (int i = 0; i < nums.length; i++) {

            if (count == 0) {
                count++;
                el = nums[i];
            } 
            else if (el == nums[i]) {
                count++;
            } 
            else {
                count--;
            }
        }

        // Step 2: Verify the frequency of the candidate
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == el) {
                max++;
            }
        }

        // Return the candidate if its frequency is greater than n/2
        if (max > nums.length / 2) {
            return el;
        }

        return -1;
    }
}

/*
Approach:
1. Use Boyer-Moore Voting Algorithm to find a candidate.
2. Count the candidate's occurrences.
3. If its frequency is greater than n/2, return it.

Time Complexity: O(n)
Space Complexity: O(1)
*/
