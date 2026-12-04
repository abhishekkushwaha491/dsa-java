# Set Matrix Zeroes – LeetCode 73

## Problem
Given an `m × n` integer matrix, if an element is `0`, set its entire row and column to `0`.

The operation must be performed in-place.


## Approach 1: Brute Force (Temporary Matrix)

### Thought Process
1. Create a separate matrix to preserve the original matrix.
2. Copy all elements from the original matrix into the temporary matrix.
3. Traverse the original matrix and whenever a zero is found:
   - Set the corresponding row to zero in the temporary matrix.
   - Set the corresponding column to zero in the temporary matrix.
4. Copy the temporary matrix back into the original matrix.

### Java Code

class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] temp = new int[m][n];

        // Copy original matrix
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                temp[i][j] = matrix[i][j];
            }
        }

        // Find zeros in original matrix
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(matrix[i][j] == 0) {

                    // Make entire row zero
                    for(int k = 0; k < n; k++) {
                        temp[i][k] = 0;
                    }

                    // Make entire column zero
                    for(int k = 0; k < m; k++) {
                        temp[k][j] = 0;
                    }
                }
            }
        }

        // Copy temp back to original matrix
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                matrix[i][j] = temp[i][j];
            }
        }
    }
}

### Complexity Analysis
- Time Complexity: O(m × n × (m + n)) in the worst case.
- Space Complexity: O(m × n) for the temporary matrix.


## Approach 2: Better (Separate Row and Column Arrays)

### Thought Process
Instead of creating another matrix, we can maintain two separate arrays:

- `row[]` stores whether a particular row contains zero.
- `col[]` stores whether a particular column contains zero.

Steps:
1. Traverse the matrix and identify all original zeroes.
2. Mark their corresponding rows and columns.
3. Traverse the matrix again.
4. If `row[i]` or `col[j]` is true, make `matrix[i][j] = 0`.

### Java Code

class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean[] row = new boolean[m];
        boolean[] col = new boolean[n];

        // Mark rows and columns containing zero
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(matrix[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Set corresponding elements to zero
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(row[i] || col[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}

### Complexity Analysis
- Time Complexity: O(m × n).
- Space Complexity: O(m + n) for the row and column arrays.


## Approach 3: Optimal (In-place Marking)

### Thought Process
We can optimize the space complexity to O(1) by using the first row and first column as markers.

Instead of creating separate arrays:

- `matrix[i][0]` indicates whether row `i` should become zero.
- `matrix[0][j]` indicates whether column `j` should become zero.

However, the first row and first column are also used for storing markers. Therefore, we need two boolean variables:

- `firstRowImpacted`
- `firstColImpacted`

Steps:

1. Check whether the first row contains zero.
2. Check whether the first column contains zero.
3. Traverse the remaining matrix and mark the corresponding first-row and first-column positions whenever a zero is found.
4. Traverse the remaining matrix again and set elements to zero using these markers.
5. Finally, handle the first row and first column separately using the boolean variables.

### Java Code

class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean firstRowImpacted = false;
        boolean firstColImpacted = false;

        // Check if first column contains zero
        for(int row = 0; row < m; row++) {
            if(matrix[row][0] == 0) {
                firstColImpacted = true;
                break;
            }
        }

        // Check if first row contains zero
        for(int col = 0; col < n; col++) {
            if(matrix[0][col] == 0) {
                firstRowImpacted = true;
                break;
            }
        }

        // Mark corresponding rows and columns
        for(int i = 1; i < m; i++) {
            for(int j = 1; j < n; j++) {

                if(matrix[i][j] == 0) {
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }

        // Set elements to zero using markers
        for(int i = 1; i < m; i++) {
            for(int j = 1; j < n; j++) {

                if(matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Handle first row
        if(firstRowImpacted) {
            for(int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        // Handle first column
        if(firstColImpacted) {
            for(int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}

### Complexity Analysis
- Time Complexity: O(m × n).
- Space Complexity: O(1), because we use only two boolean variables and modify the original matrix.



## Comparison of All Three Approaches

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(m × n × (m + n)) | O(m × n) |
| Better | O(m × n) | O(m + n) |
| Optimal | O(m × n) | O(1) |

## Key Concepts Learned

1. Brute Force: Using an additional matrix to preserve original data.
2. Auxiliary Arrays: Using separate arrays to track rows and columns.
3. In-place Marking: Using existing matrix positions to store information.
4. Space Optimization: Reducing extra space from O(m + n) to O(1).
5. Boolean Flags: Handling special cases involving the first row and first column.

Final Takeaway: The optimal approach uses the first row and first column as markers, achieving O(m × n) time complexity and O(1) auxiliary space.
