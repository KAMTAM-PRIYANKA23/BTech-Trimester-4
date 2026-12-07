# Day 02 — Algorithm Optimization

**Single-Pass Aggregation · Cyclic String Transformations**

[Portfolio](../../../README.md) / [DSA3](../../README.md) / [Practicals](../README.md)

---

## 01. Minimum and Maximum Sum

[Java Implementation](./MaxMinSum.java)

Find the smallest and largest sums obtainable by selecting four of five integers.

Instead of sorting, maintain the total, minimum and maximum during one traversal.

```text
Input: 1 2 3 4 5
Total: 15

Minimum sum = 15 - 5 = 10
Maximum sum = 15 - 1 = 14
```

**Complexity:** O(n) generalized time and O(1) auxiliary space. The program reads exactly five integers.

**Limitation:** Uses int rather than long, risking overflow. Its labeled output differs from the required space-separated format.

## 02. String Rotations

[Java Implementation](./StringRotations.java)

Generate cyclic left rotations by saving the first character, shifting the remaining characters and appending the saved character.

```text
ABCD → BCDA → CDAB → DABC
```

**Complexity:** O(n²) time and O(n) auxiliary space.

The quadratic output size comes from printing n rotations of n characters each. Repeated characters may produce duplicate rotations.

## ▶️ Execution

```powershell
javac MaxMinSum.java
java MaxMinSum
```

For rotations, compile and run StringRotations instead.

[Original Problem Statements](./Programs%20in%20DSA%2031st%20July.txt)

Examples illustrate expected behavior; runtime tests have not been independently performed.

---

[← Day 01](../Day%201/) • [Practicals](../README.md)
