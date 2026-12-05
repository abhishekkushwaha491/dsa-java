# LeetCode 48 – Rotate Image

  -->Problem:** Rotate an `n x n` matrix 90 degrees clockwise.

## Approach 1: Brute Force (Using Extra Matrix)

### Thought Process
- Create an additional `n x n` matrix to store the rotated elements.
- Observe that the last row of the original matrix becomes the first column of the rotated matrix.
- Traverse the original matrix and place each element at its new position.
- The index mapping is: `matrix[i][j] -> temp[j][n-1-i]`.
- Finally, copy the temporary matrix back into the original matrix.

### Java Code

class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int[][] temp = new int[n][n];

        // Store elements in rotated positions
        for(int i = n-1; i >= 0; i--) {
            for(int j = 0; j < n; j++) {
                temp[j][n-1-i] = matrix[i][j];
            }
        }

        // Copy rotated matrix back
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = temp[i][j];
            }
        }
    }
}

### Complexity Analysis
- Time Complexity: O(n²) – Traversing and copying the matrix.
- Space Complexity: O(n²) – Extra matrix is used.


## Approach 2: Optimal (Transpose + Reverse)

### Thought Process

Instead of using an extra matrix, we can rotate the original matrix in-place using two operations.

Step 1: Transpose the Matrix
- Swap `matrix[i][j]` with `matrix[j][i]`.
- Use `j = i + 1` to avoid swapping elements twice.
- Rows become columns and columns become rows.

Step 2: Reverse Every Row
- Initialize two pointers: `left = 0` and `right = n-1`.
- Swap the leftmost and rightmost elements.
- Move both pointers towards the center.
- Repeat for every row.

After these two operations, the matrix is rotated 90 degrees clockwise.

### Java Code

class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: Transpose the matrix
        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse every row
        for(int i = 0; i < n; i++) {
            int left = 0;
            int right = n-1;

            while(left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }
}


### Complexity Analysis
- Time Complexity: O(n²) – Transposing and reversing all rows.
- Space Complexity: O(1) – Rotation is performed in-place without using an extra matrix.


## Key Takeaways
- Transpose swaps rows and columns.
- Reversing every row after transposing gives a 90° clockwise rotation.
- In-place operations help optimize space complexity.
- Always look for ways to modify the original data structure instead of creating unnecessary extra storage.
