# 8. String to Integer (atoi)

**Platform:** LeetCode  
**Difficulty:** Medium  
**Topic:** String, Simulation

### Problem
Implement the `myAtoi(String s)` function, which converts a string into a 32-bit signed integer.

Follow these rules:
1. Ignore leading whitespace.
2. Check for an optional `+` or `-` sign.
3. Read digits until a non-digit character appears.
4. If no digits are found, return `0`.
5. Handle integer overflow by clamping the result to the 32-bit integer range.

### Approach: String Traversal

1. Initialize an index `i` and skip all leading spaces.
2. If the string contains only spaces, return `0`.
3. Check the sign:
   - `-` means negative.
   - `+` means positive.
   - Otherwise, assume positive.
4. Traverse the string while the current character is a digit.
5. Convert each character into its numeric value using `s.charAt(i) - '0'`.
6. Before updating the number, check whether the next digit will cause overflow.
7. Apply the sign and return the result.

### Java Code

```java
class Solution {
    public int myAtoi(String s) {

        int i = 0;
        int n = s.length();

        // Step 1: Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check empty string
        if (i == n) return 0;

        // Step 3: Check sign
        int sign = 1;

        if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if (s.charAt(i) == '+') {
            i++;
        }

        // Step 4: Convert digits
        long num = 0;

        long limit = (sign == 1)
                     ? Integer.MAX_VALUE
                     : 2147483648L;

        while (i < n && s.charAt(i) >= '0'
                     && s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';

            // Step 5: Check overflow before multiplication
            if (num > (limit - digit) / 10) {
                return (sign == 1)
                       ? Integer.MAX_VALUE
                       : Integer.MIN_VALUE;
            }

            num = num * 10 + digit;

            i++;
        }

        return (int) (num * sign);
    }
}
```

### Complexity Analysis

- **Time Complexity:** O(n) — We traverse the string at most once.
- **Space Complexity:** O(1) — Only a constant amount of extra space is used.

### Important Concepts

1. `charAt(i)` – Access a character at a particular index.
2. `s.charAt(i) - '0'` – Convert a digit character into an integer.
3. `Integer.MAX_VALUE` – Maximum value of a Java integer (2147483647).
4. `Integer.MIN_VALUE` – Minimum value of a Java integer (-2147483648).
5. `sign` – Keeps track of positive or negative numbers.
6. Overflow checking – Check the limit before multiplying by 10.

### Edge Cases

| Input | Output |
|---|---:|
| `"42"` | 42 |
| `"   -42"` | -42 |
| `"4193 with words"` | 4193 |
| `"words and 987"` | 0 |
| `"-91283472332"` | -2147483648 |
| `"91283472332"` | 2147483647 |
| `"+"` | 0 |
| `"   "` | 0 |

**Key Learning:** Always check integer overflow before performing multiplication and addition, not after.
