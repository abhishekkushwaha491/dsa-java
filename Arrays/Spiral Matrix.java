# Spiral Matrix – LeetCode

Approach: Boundary Traversal (Direction-Based)

 1. Thinking Process

The idea is to traverse the matrix in a spiral order using four boundaries:

- `top` – Represents the uppermost row.
- `down` – Represents the bottommost row.
- `left` – Represents the leftmost column.
- `right` – Represents the rightmost column.

We use a direction variable (`dir`) to control the traversal.

There are four possible directions:

- `0` → Left to Right
- `1` → Top to Bottom
- `2` → Right to Left
- `3` → Bottom to Top

After completing each direction, we shrink the corresponding boundary and move to the next direction.

Once all four directions are completed, we reset the direction to `0`.

 2. Procedure

1. Initialize all four boundaries.
2. Traverse the top row from left to right and increment `top`.
3. Traverse the right column from top to bottom and decrement `right`.
4. Traverse the bottom row from right to left and decrement `down`.
5. Traverse the left column from bottom to top and increment `left`.
6. Increment the direction variable and reset it to `0` after reaching `4`.
7. Repeat until `top > down` or `left > right`.


class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        int top = 0;
        int down = m - 1;

        int left = 0;
        int right = n - 1;

        int dir = 0;

        while(top <= down && left <= right){

            // Direction 0: Left to Right
            if(dir == 0){
                for(int i = left; i <= right; i++){
                    list.add(matrix[top][i]);
                }
                top++;
            }

            // Direction 1: Top to Bottom
            if(dir == 1){
                for(int i = top; i <= down; i++){
                    list.add(matrix[i][right]);
                }
                right--;
            }

            // Direction 2: Right to Left
            if(dir == 2){
                for(int i = right; i >= left; i--){
                    list.add(matrix[down][i]);
                }
                down--;
            }

            // Direction 3: Bottom to Top
            if(dir == 3){
                for(int i = down; i >= top; i--){
                    list.add(matrix[i][left]);
                }
                left++;
            }

            dir++;

            if(dir == 4){
                dir = 0;
            }
        }

        return list;
    }
}

 4. Complexity Analysis

Time Complexity: O(m × n)

- Every matrix element is visited exactly once.
- Therefore, we traverse all `m × n` elements.

Auxiliary Space Complexity: O(1)

- We use only four boundary variables and one direction variable.
- The output list requires O(m × n) space, which is excluded from auxiliary space.
