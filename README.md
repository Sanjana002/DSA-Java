# DSA-Java

Data structures and algorithms practice in Java, organized by pattern. Part of my preparation for Java backend roles. Each solution includes the approach and its time and space complexity.

## Progress

**Solved: 7** | Easy: 2 | Medium: 5 | Hard: 0

## Solved problems

### Arrays and Hashing

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | HashMap, complement lookup | O(n) | O(n) | [Code](arrays-hashing/TwoSum.java) |
| 2 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | HashMap, canonical key (26-count array) | O(m·k) | O(m·k) | [Code](arrays-hashing/GroupAnagrams.java) |
| 3 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | HashMap + min-heap of size k | O(n log k) | O(n) | [Code](arrays-hashing/Top%20K%20Frequent%20Elements.java) |
| 4 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Prefix sum + HashMap | O(n) | O(n) | [Code](arrays-hashing/SubArraySumEqualsK.java) |
| 5 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | HashSet, sequence start check | O(n) | O(n) | [Code](arrays-hashing/Longest%20Consecutive%20Sequence.java) |
| 6 | [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | Easy | HashMap, last seen index | O(n) | O(n) | [Code](arrays-hashing/Contains%20Duplicate%20II.java) |
| 7 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix and suffix products | O(n) | O(1) extra | [Code](arrays-hashing/Product%20Of%20Array%20Except%20Self.java) |

*m = number of strings, k = max string length, n = array length.*

## Patterns covered

- **Complement lookup:** store seen values, check `target - current` (Two Sum)
- **Canonical key:** map equivalent items to the same key (Group Anagrams)
- **Top-K with a heap:** min-heap capped at size k (Top K Frequent)
- **Prefix sum + map:** works with negative numbers, unlike two pointers (Subarray Sum Equals K)
- **Sequence start check:** only count from the first element of a run (Longest Consecutive)
- **Prefix and suffix passes:** O(1) extra space (Product of Array Except Self)

## Repository structure

Folders are created as each topic is started. Only `arrays-hashing/` exists so far.

```
DSA-Java/
├── arrays-hashing/          [in progress] frequency map, prefix sum, complement lookup
├── strings/                 palindromes, anagrams, parsing, string matching
├── two-pointers/            opposite ends, fast/slow, merging sorted arrays
├── sliding-window/          fixed and variable window, window with map/set
├── stack-queue/             monotonic stack, valid parentheses, expression evaluation, deque
├── binary-search/           on sorted arrays, on answer, rotated arrays
├── sorting/                 custom comparators, merge/quick sort, cyclic sort, counting sort
├── intervals/               merge, insert, overlap, meeting rooms
├── linked-list/             reverse, fast/slow, merge, cycle detection
├── trees/                   traversals (DFS/BFS), BST, LCA, diameter, path sums
├── tries/                   prefix tree, word search, autocomplete
├── heap-priority-queue/     top-K, k-way merge, two heaps (median), scheduling
├── recursion-backtracking/  recursion basics (factorial, fibonacci, power, tower of hanoi),
│                            divide and conquer, memoization intro, subsets, permutations,
│                            combinations, N-Queens, word search
├── graphs/                  BFS/DFS, islands, topological sort, union-find, shortest path
├── dynamic-programming/     1D, 2D, knapsack, LIS/LCS, partition, grid paths
├── greedy/                  interval scheduling, jump game, activity selection
├── bit-manipulation/        XOR tricks, masks, counting bits
├── math/                    gcd, primes, modular arithmetic, number tricks
└── design/                  LRU cache, min stack, iterators, rate limiter
```

### Suggested order
1. Arrays/Hashing, Strings, Two Pointers, Sliding Window
2. Stack/Queue, Binary Search, Sorting, Intervals
3. Recursion basics, Linked List, Trees, Heap/Priority Queue
4. Backtracking, Graphs, Tries
5. Dynamic Programming, Greedy
6. Bit Manipulation, Math, Design

## Notes

Concept notes and interview prep live in [Java-Backend-Notes](https://github.com/Sanjana002/Java-Backend-Notes).

## Language and tooling

Java 21, solutions tested on LeetCode.