## Reverse Words in a String

### Approach: Reverse Entire String + Reverse Each Word

**Algorithm:**
1. Convert the input string into a character array.
2. Reverse the entire character array.
3. Use two pointers (`left` and `right`) to process individual words.
4. Skip extra spaces between words.
5. Copy each word to its correct position and reverse it.
6. Remove the trailing space, if present.
7. Return the resulting string.

### Java Solution

```java
class Solution {
    public String reverseWords(String s) {

        char[] arr = s.toCharArray();

        // Reverse the entire string
        reverse(arr, 0, arr.length - 1);

        int i = 0;
        int left = 0;
        int right = 0;

        while (i < arr.length) {

            // Skip extra spaces
            while (i < arr.length && arr[i] == ' ') {
                i++;
            }

            if (i == arr.length) {
                break;
            }

            left = right;

            // Copy current word
            while (i < arr.length && arr[i] != ' ') {
                arr[right++] = arr[i++];
            }

            // Reverse current word
            reverse(arr, left, right - 1);

            // Add space between words
            if (right < arr.length) {
                arr[right++] = ' ';
            }
        }

        // Remove trailing space if present
        if (right > 0 && arr[right - 1] == ' ') {
            right--;
        }

        return new String(arr, 0, right);
    }

    public void reverse(char[] arr, int left, int right) {

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
```

### Example

**Input:**
s = "  the sky is blue  "
```

**Output:**
"blue is sky the"
```

### Complexity Analysis

- **Time Complexity:** O(n)
  - Reversing the entire string takes O(n).
  - Processing and reversing individual words takes O(n).

- **Space Complexity:** O(n)
  - `toCharArray()` creates a new character array of size n.
  - The remaining operations use O(1) auxiliary space.

### Key Takeaway

Reversing the entire string reverses both the word order and individual characters. Reversing each word again restores its original character order while maintaining the reversed word order.
