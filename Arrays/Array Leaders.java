# Array Leaders

## Approach
An element is called a leader if it is greater than or equal to all the elements on its right side.

We use the **Right-to-Left Traversal** approach to solve this problem efficiently.

### Algorithm
1. Initialize `maxRight` with the last element because the last element is always a leader.
2. Add the last element to the result list.
3. Traverse the array from right to left.
4. If the current element is greater than or equal to `maxRight`, add it to the list.
5. Update `maxRight` with the current element.
6. Reverse the list to maintain the original array order.

## Java Code

import java.util.*;

class Solution {
    static ArrayList<Integer> leaders(int arr[]) {

        ArrayList<Integer> list = new ArrayList<>();

        int maxRight = arr[arr.length - 1];
        list.add(maxRight);

        // Traverse from right to left
        for(int i = arr.length - 2; i >= 0; i--){
            if(arr[i] >= maxRight){
                list.add(arr[i]);
                maxRight = arr[i];
            }
        }

        // Maintain original order
        Collections.reverse(list);

        return list;
    }
}

## Complexity Analysis
Time Complexity: O(n) – One traversal and reversing the result list.
Space Complexity: O(n) – To store the leader elements.

## Key Concept
The main idea is to maintain the maximum element from the right side (`maxRight`). This avoids checking every element on the right separately and reduces the time complexity from O(n²) to O(n).

