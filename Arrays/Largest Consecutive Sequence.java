
import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        if(nums.length == 0) return 0;

        HashSet<Integer> set = new HashSet<>();

        // Store all elements in HashSet for O(1) average lookup
        int maxLength = 1;

        for(int num : nums) {
            set.add(num);
        }

        // Check every element in the set
        for(int num : set) {

            // Start counting only if num is the beginning
            // of a consecutive sequence
            if(!set.contains(num - 1)) {

                int count = 1;
                int current = num;

                // Count consecutive elements
                while(set.contains(current + 1)) {
                    current++;
                    count++;
                }

                // Update maximum sequence length
                maxLength = Math.max(count, maxLength);
            }
        }

        return maxLength;
    }
}

/*
Approach:
1. Insert all array elements into a HashSet.
2. Iterate through the set.
3. Start counting only when the previous number (num - 1)
   is not present in the set.
4. Use a while loop to count consecutive numbers.
5. Update the maximum sequence length.

Time Complexity: O(n) average
Space Complexity: O(n)
*/
