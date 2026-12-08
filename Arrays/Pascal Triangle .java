
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> result = new ArrayList<>();

        // Generate each row of Pascal's Triangle
        for (int i = 0; i < numRows; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                // First and last elements of every row are always 1
                if (j == 0 || j == i) {
                    row.add(1);
                }
                else {
                    // Each element is the sum of two elements
                    // directly above it in the previous row
                    int sum = result.get(i - 1).get(j)
                            + result.get(i - 1).get(j - 1);

                    row.add(sum);
                }
            }

            // Add the completed row to the triangle
            result.add(row);
        }

        return result;
    }
}

/*
 * Time Complexity: O(n^2)
 * Space Complexity: O(n^2)
 *
 * n = numRows
 */
