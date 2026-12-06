
class Solution {
    public List<Integer> majorityElement(int[] nums) {

        // Step 1: Find two potential majority candidates
        int count1 = 0, maj1 = 0;
        int count2 = 0, maj2 = 0;

        for (int num : nums) {

            // If the number matches the first candidate
            if (num == maj1) {
                count1++;
            }

            // If the number matches the second candidate
            else if (num == maj2) {
                count2++;
            }

            // If the first candidate has zero votes
            else if (count1 == 0) {
                maj1 = num;
                count1++;
            }

            // If the second candidate has zero votes
            else if (count2 == 0) {
                maj2 = num;
                count2++;
            }

            // Cancel out votes when both candidates have votes
            else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify the actual frequencies
        int freq1 = 0, freq2 = 0;

        for (int num : nums) {
            if (num == maj1) {
                freq1++;
            }
            else if (num == maj2) {
                freq2++;
            }
        }

        // Step 3: Store candidates occurring more than n/3 times
        List<Integer> list = new ArrayList<>();

        if (freq1 > nums.length / 3) {
            list.add(maj1);
        }

        if (freq2 > nums.length / 3) {
            list.add(maj2);
        }

        return list;
    }
}

/*
Approach: Extended Boyer-Moore Voting Algorithm

Time Complexity: O(n)
- First traversal: O(n)
- Second traversal: O(n)

Space Complexity: O(1)
- Only a fixed number of variables are used.
- Output list is excluded.
*/
