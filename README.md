# DSA-Java

Data structures and algorithms practice in Java, organized by pattern. Part of my preparation for Java backend roles. Every solution has a header comment with the approach and its time and space complexity.

## Progress

**Solved: 19** | Easy: 6 | Medium: 13 | Hard: 0


## Solved problems

### Arrays and Hashing

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | HashMap, complement lookup | O(n) | O(n) | [Code](arrays-hashing/TwoSum.java) |
| 2 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | HashMap, canonical key (26-count array) | O(m·k) | O(m·k) | [Code](arrays-hashing/GroupAnagrams.java) |
| 3 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | HashMap + min-heap of size k | O(n log k) | O(n) | [Code](arrays-hashing/TopKFrequentElements.java) |
| 4 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Prefix sum + HashMap | O(n) | O(n) | [Code](arrays-hashing/SubarraySumEqualsK.java) |
| 5 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | HashSet, sequence start check | O(n) | O(n) | [Code](arrays-hashing/LongestConsecutiveSequence.java) |
| 6 | [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | Easy | HashMap, last seen index | O(n) | O(n) | [Code](arrays-hashing/ContainsDuplicateII.java) |
| 7 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix and suffix products | O(n) | O(1) extra | [Code](arrays-hashing/ProductOfArrayExceptSelf.java) |
| 8 | [4Sum II](https://leetcode.com/problems/4sum-ii/) | Medium | HashMap of pair sums | O(n²) | O(n²) | [Code](arrays-hashing/FourSumII.java) |

### Two Pointers

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 9 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Opposite-end pointers, skip non-alphanumeric | O(n) | O(1) | [Code](two-pointers/ValidPalindrome.java) |
| 10 | [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Opposite-end pointers on sorted array | O(n) | O(1) | [Code](two-pointers/TwoSumII.java) |
| 11 | [3Sum](https://leetcode.com/problems/3sum/) | Medium | Sort + two pointers, skip duplicates | O(n²) | O(1) extra | [Code](two-pointers/ThreeSum.java) |
| 12 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Opposite-end pointers, move the shorter wall | O(n) | O(1) | [Code](two-pointers/ContainerWithMostWater.java) |
| 13 | [Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Write pointer, copy non-zeros then fill zeros | O(n) | O(1) | [Code](two-pointers/MoveZeroes.java) |

### Sliding Window

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 14 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Variable window + last seen index map | O(n) | O(min(n, charset)) | [Code](sliding-window/LongestSubstringWithoutRepeatingCharacters.java) |
| 15 | [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Easy | Fixed window | O(n) | O(1) | [Code](sliding-window/MaximumAverageSubarrayI.java) |
| 16 | [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) | Medium | Variable window, shrink while valid | O(n) | O(1) | [Code](sliding-window/MinimumSizeSubarraySum.java) |
| 17 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | One pass, track the minimum so far | O(n) | O(1) | [Code](sliding-window/BestTimeToBuyAndSellStock.java) |

### Heap / Priority Queue

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 18 | [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) | Medium | HashMap + min-heap with custom comparator | O(n log k) | O(n) | [Code](heap-priority-queue/TopKFrequentWords.java) |

### Design

| # | Problem | Difficulty | Pattern | Time | Space | Solution |
|---|---------|------------|---------|------|-------|----------|
| 19 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | HashMap + doubly linked list with dummy head/tail | O(1) per op | O(capacity) | [Code](design/LRUCache.java) |

*m = number of strings, k = max string length, n = array length.*

## Patterns covered

- **Complement lookup:** store seen values, check `target - current` (Two Sum)
- **Canonical key:** map equivalent items to the same key (Group Anagrams)
- **Top-K with a heap:** min-heap capped at size k (Top K Frequent)
- **Prefix sum + map:** works with negative numbers, unlike two pointers (Subarray Sum Equals K)
- **Sequence start check:** only count from the first element of a run (Longest Consecutive)
- **Prefix and suffix passes:** O(1) extra space (Product of Array Except Self)
- **Opposite-end two pointers:** sorted input, move the pointer that can improve the answer (Two Sum II, Container With Most Water)
- **Sort + two pointers with duplicate skipping:** (3Sum)
- **Write pointer:** one forward pass, pointers never move backward (Move Zeroes)
- **Fixed and variable sliding window:** (Maximum Average Subarray, Minimum Size Subarray Sum, Longest Substring)
- **Doubly linked list + HashMap:** O(1) cache operations (LRU Cache)

## Repository structure

Folders are created as each topic is started. Existing folders are marked below.

```
DSA-Java/
├── arrays-hashing/          [exists] frequency map, prefix sum, complement lookup
├── two-pointers/            [exists] opposite ends, write pointer, fast/slow, merging sorted arrays
├── sliding-window/          [exists] fixed and variable window, window with map/set
├── heap-priority-queue/     [exists] top-K, k-way merge, two heaps (median), scheduling
├── design/                  [exists] LRU cache, min stack, iterators, rate limiter
├── strings/                 palindromes, anagrams, parsing, string matching
├── stack-queue/             monotonic stack, valid parentheses, expression evaluation, deque
├── binary-search/           on sorted arrays, on answer, rotated arrays
├── sorting/                 custom comparators, merge/quick sort, cyclic sort, counting sort
├── intervals/               merge, insert, overlap, meeting rooms
├── linked-list/             reverse, fast/slow, merge, cycle detection
├── trees/                   traversals (DFS/BFS), BST, LCA, diameter, path sums
├── tries/                   prefix tree, word search, autocomplete
├── recursion-backtracking/  recursion basics, divide and conquer, memoization intro,
│                            subsets, permutations, combinations, N-Queens, word search
├── graphs/                  BFS/DFS, islands, topological sort, union-find, shortest path
├── dynamic-programming/     1D, 2D, knapsack, LIS/LCS, partition, grid paths
├── greedy/                  interval scheduling, jump game, activity selection
├── bit-manipulation/        XOR tricks, masks, counting bits
└── math/                    gcd, primes, modular arithmetic, number tricks
```

### Suggested order
1. Arrays/Hashing, Strings, Two Pointers, Sliding Window
2. Stack/Queue, Binary Search, Sorting, Intervals
3. Recursion basics, Linked List, Trees, Heap/Priority Queue
4. Backtracking, Graphs, Tries
5. Dynamic Programming, Greedy
6. Bit Manipulation, Math, Design

## Up next (rolled over)

- [ ] [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) (sliding window)

## Revision list

Problems I re-solve from scratch on a schedule. See the improvement log in [Java-Backend-Notes](https://github.com/Sanjana002/Java-Backend-Notes/blob/main/interview-prep/areas-of-improvement.md).

| Problem | Why | Next re-solve |
|---------|-----|---------------|
| LRU Cache | Core design question | Dec 6 |
| Longest Consecutive Sequence | Needed to peek at the solution | Dec 6 |
| Top K Frequent Words | Comparator syntax | Dec 9 |
| Group Anagrams | Both approaches | Dec 9 |

## File conventions

- One file per problem, named in PascalCase without spaces (for example `TwoSum.java`).
- Each file starts with a header comment:

```java
/*
 * LeetCode 1: Two Sum (Easy)
 * https://leetcode.com/problems/two-sum/
 * Pattern: HashMap, complement lookup
 * Approach: one pass, store value -> index, check target - current before inserting
 * Time: O(n)   Space: O(n)
 */
```

- No debug prints in committed code. Edge cases tested before committing.
- Commit one problem at a time with a clear message, for example `Add Move Zeroes write-pointer solution`.

## Notes

Concept notes and interview prep live in [Java-Backend-Notes](https://github.com/Sanjana002/Java-Backend-Notes).

## Language and tooling

Java 21, solutions tested on LeetCode.
