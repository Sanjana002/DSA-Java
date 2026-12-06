Here is a brief, structured note on why this comparator is written this way and the critical bug it prevents.

---

### **Key Takeaway**

In Java, when comparing frequency counts (`Integer` objects) inside a `PriorityQueue`, **never use `==` or subtraction (`a - b`)**. Always use `.equals()` or `Integer.compare()`.

---

### **1. The Problem: Integer Caching (`==`)**

In Java, `Integer` is an object, not a primitive `int`.

* Java caches `Integer` objects **only in the range `-128` to `127**`.
* For values in that range (e.g., `5`), `==` checks reference equality and returns `true` because both `Integer` objects point to the same cached memory address.
* For values **$\ge 128$** (or $\le -129$), Java instantiates **new** objects on the heap. Even if both hold the value `128`, `==` evaluates to `false` because they have different memory addresses.

#### **Example Bug with `==**`

```java
// Comparator written incorrectly using ==
(a, b) -> (a.getValue() == b.getValue()) 
          ? b.getKey().compareTo(a.getKey()) 
          : a.getValue() - b.getValue()

// Test Scenario 1: Frequencies are 5 (Within Cache Range)
Integer freqA = 5, freqB = 5;
freqA == freqB; // true -> Correctly triggers tie-breaker b.getKey().compareTo(a.getKey())

// Test Scenario 2: Frequencies are 128 (Outside Cache Range)
Integer freqA = 128, freqB = 128;
freqA == freqB; // false! -> Fails tie-breaker and evaluates 128 - 128 = 0

```

> **Consequence:** For counts $\ge 128$, equal-frequency words fail the tie-breaking condition, causing the min-heap to order tied words unpredictably or in reverse order.

---

### **2. The Problem: Integer Overflow (`a - b`)**

Using `a.getValue() - b.getValue()` is risky if values can be extremely large positive or negative numbers, leading to integer overflow/underflow errors.

---

### **3. The Solution: Use `.equals()` and `Integer.compare()**`

```java
PriorityQueue<Pair<String, Integer>> pq = new PriorityQueue<>(
    (a, b) -> a.getValue().equals(b.getValue()) ? 
              b.getKey().compareTo(a.getKey()) : 
              Integer.compare(a.getValue(), b.getValue())
);

```

| Method | Role in Comparator | Why It's Safe |
| --- | --- | --- |
| **`a.getValue().equals(b.getValue())`** | Checks frequency equality for the ternary condition | Compares the underlying **primitive values**, not memory references. Works safely for any integer value (e.g., `128.equals(128)` is `true`). |
| **`Integer.compare(a.getValue(), b.getValue())`** | Compares frequency sizes | Safely returns `-1`, `0`, or `1` without risk of integer overflow. |

---

### **Quick Reference Summary**

```java
// ❌ WRONG (Fails for counts >= 128 and risks overflow)
a.getValue() == b.getValue() ? ... : a.getValue() - b.getValue()

// ✅ CORRECT (Safe for all values)
a.getValue().equals(b.getValue()) ? ... : Integer.compare(a.getValue(), b.getValue())

```