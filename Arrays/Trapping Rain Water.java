## Trapping Rain Water – Two Pointer Approach

### Java Solution

class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int trappedWater = 0;

        while (left < right) {

            if (height[left] < height[right]) {

                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    trappedWater += leftMax - height[left];
                }

                left++;
            } 
            else {

                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    trappedWater += rightMax - height[right];
                }

                right--;
            }
        }

        return trappedWater;
    }
}

### Approach
  
We optimize the solution using the **Two Pointer Technique**, reducing auxiliary space from O(n) to O(1).

1. Initialize two pointers: `left` at the beginning and `right` at the end of the array.
2. Maintain two variables:
   - `leftMax`: Maximum height encountered from the left.
   - `rightMax`: Maximum height encountered from the right.
3. Compare `height[left]` and `height[right]`:
   - If `height[left] < height[right]`, process the left side.
   - Otherwise, process the right side.
4. Update the corresponding maximum height.
5. If the current height is smaller than the maximum height, calculate and add the trapped water.
6. Move the corresponding pointer towards the center.
7. Repeat until both pointers meet.

### Complexity Analysis
- Time Complexity:** O(n) – Both pointers traverse the array at most once.
- Space Complexity:** O(1) – Only a constant number of variables are used.
