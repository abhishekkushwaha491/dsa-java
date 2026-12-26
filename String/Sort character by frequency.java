# 451. Sort Characters By Frequency

**Approach:** HashMap + Custom Sorting

### Intuition

The goal is to arrange characters in descending order of their frequency.

We use a HashMap to count the frequency of every character. Then, we convert the string into a Character array and sort it using a custom comparator.

The comparator follows two rules:
1. Characters with higher frequency come first.
2. If frequencies are equal, characters are sorted by ascending ASCII value.

Finally, we construct the result using StringBuilder.

### Java Solution

```java
class Solution {
    public String frequencySort(String s) {

        // Step 1: Count character frequencies
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Convert string into Character array
        Character[] arr = new Character[s.length()];

        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i);
        }

        // Step 3: Sort by frequency (descending)
        // Tie-breaker: ASCII value (ascending)
        Arrays.sort(arr, (a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return map.get(b) - map.get(a);
            }
            return a - b;
        });

        // Step 4: Build result
        StringBuilder sb = new StringBuilder();

        for (char ch : arr) {
            sb.append(ch);
        }

        return sb.toString();
    }
}
```

### Complexity Analysis

Let n be the length of the input string.

- Frequency counting: O(n)
- Creating Character array: O(n)
- Sorting: O(n log n)
- Building result: O(n)

**Time Complexity:** O(n log n)

**Space Complexity:** O(n)

### Key Learnings

- HashMap's `getOrDefault()` for frequency counting.
- Custom Comparator using `Arrays.sort()`.
- Descending order using `map.get(b) - map.get(a)`.
- Tie-breaking using ASCII values.
- StringBuilder for efficient string construction.

### Pattern

HashMap + Sorting + Custom Comparator
