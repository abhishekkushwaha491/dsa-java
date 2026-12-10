
class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

        // Step 1: Store the sum of every pair from nums3 and nums4.
        // Key = Pair sum, Value = Frequency of that sum.
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums3.length; i++) {
            for (int j = 0; j < nums4.length; j++) {

                int sum = nums3[i] + nums4[j];

                // Increase the frequency of the pair sum.
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;

        // Step 2: Find complementary pair sums from nums1 and nums2.
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {

                int sum = nums1[i] + nums2[j];

                // Find the frequency of the required complementary sum.
                // Both pair sums together must equal zero.
                count += map.getOrDefault(-sum, 0);
            }
        }

        return count;
    }
}

/*
Approach: HashMap (Pair Sum)

1. Calculate all possible pair sums of nums3 and nums4.
2. Store each sum and its frequency in a HashMap.
3. Calculate pair sums of nums1 and nums2.
4. For each sum, search for its negative in the HashMap.
5. Add its frequency to the answer.

Time Complexity: O(n^2)
Space Complexity: O(n^2)

Where n is the length of each array.
*/
