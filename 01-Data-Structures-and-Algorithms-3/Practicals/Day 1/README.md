# Day 01 — Fundamental Algorithms

**Arrays · Searching · Sorting · Numerical Processing**

[Portfolio](../../../README.md) / [DSA3](../../README.md) / [Practicals](../README.md)

---

## 💻 Implementations

| Program | Approach | Time | Auxiliary Space |
|---|---|:---:|:---:|
| [Reverse Array](./ReverseOfArray.java) | Traverse backward without modifying the array | O(n) | O(1) |
| [Minimum and Maximum](./PrintSmallestLargestInArray.java) | Track extrema in one traversal | O(n) | O(1) |
| [Linear Search](./LinearSearch.java) | Sequential target comparison | O(n) | O(1) |
| [Bubble Sort](./BubbleSort.java) | Compare and swap adjacent elements | O(n²) | O(1) |
| [Case Conversion](./Conversion.java) | ASCII character arithmetic | O(n) | O(1) |
| [Digit Sum](./SumOfAllDigitsInAnNumber.java) | Repeated modulo and division | O(log N) | O(1) |

Input storage is excluded from auxiliary space.

## 🔍 Example Transformations

| Algorithm | Input | Expected Result |
|---|---|---|
| Reverse | 10 20 30 40 | 40 30 20 10 |
| Extrema | 5 2 9 1 7 | Min: 1, Max: 9 |
| Bubble Sort | 64 25 12 22 | 12 22 25 64 |
| Case Conversion | Hello 123 | hELLO 123 |
| Digit Sum | 9875 | 29 → 11 → 2 |

## Implementation Notes

- Bubble sort has no early-exit optimization.
- Extrema calculation requires a nonempty array.
- Case conversion handles ASCII English letters.
- Linear search resets its flag on nonmatching elements and does not return the required index. The original source is preserved.

## ▶️ Execution

```powershell
javac BubbleSort.java
java BubbleSort
```

Sample input: `4` followed by `64 25 12 22`.

Examples are derived from the source and exercise specifications, not independently executed tests.

[Original Problem Statements](./Programs%20in%20DSA.txt)

---

[← Practicals](../README.md) • [Day 02 →](../Day%202/)
