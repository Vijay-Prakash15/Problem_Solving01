# Variable Size Sliding Window

> A complete guide from basics to mastery: concepts, templates, patterns, and a curated problem list across platforms.

---

## Table of Contents
1. [What is a Sliding Window?](#1-what-is-a-sliding-window)
2. [Fixed vs Variable Size](#2-fixed-vs-variable-size)
3. [What is Variable Size Sliding Window?](#3-what-is-variable-size-sliding-window)
4. [When to Use It (Identification)](#4-when-to-use-it-identification)
5. [Core Template](#5-core-template)
6. [Pattern Types](#6-pattern-types)
7. [Common Mistakes](#7-common-mistakes)
8. [Complexity](#8-complexity)
9. [My Solved Questions](#9-my-solved-questions)
10. [Problem List by Pattern](#10-problem-list-by-pattern)
11. [Must-Master Top 15](#11-must-master-top-15)
12. [Progress Tracker](#12-progress-tracker)

---

## 1. What is a Sliding Window?

A sliding window is a technique where you maintain a **contiguous range** (subarray / substring) using two pointers, `left` and `right`, and move the range across the data instead of recomputing from scratch. This turns many O(N²) brute-force solutions into O(N).

```
arr = [2, 1, 5, 1, 3, 2]
       L        R
      [2, 1, 5]  -> window
```

---

## 2. Fixed vs Variable Size

| Aspect | Fixed Size | Variable Size |
|---|---|---|
| Window length | Given as `k` | Changes while moving |
| Goal | Best value among all windows of size `k` | Longest / shortest / count of windows satisfying a condition |
| Left pointer | Moves in lockstep with right | Moves only when condition breaks (or is met) |
| Example | Max sum subarray of size k | Smallest subarray with sum >= target |

---

## 3. What is Variable Size Sliding Window?

The window **grows** by moving `right` and **shrinks** by moving `left`, based on a condition. The size is not given. You discover it.

Two flavours:

1. **Longest window** where a condition stays valid (e.g. longest substring with at most K distinct characters).
   Expand always, shrink only when the window becomes **invalid**.
2. **Shortest window** where a condition becomes valid (e.g. smallest subarray with sum >= target).
   Expand until **valid**, then shrink as much as possible while it stays valid.

---

## 4. When to Use It (Identification)

Use it when:
- The input is an **array or string** and the answer involves a **contiguous** part.
- The question asks for **longest / shortest / count** of subarrays or substrings.
- There is a **condition**: sum, distinct count, frequency, product, number of zeros, etc.
- Elements are generally **non-negative** (for sum problems). With negative numbers, use prefix sum + hashmap or a monotonic deque instead.

Keywords: *"longest substring"*, *"smallest subarray"*, *"at most K"*, *"exactly K"*, *"minimum window"*, *"no repeating"*.

---

## 5. Core Template (Java)

### 5.1 Longest window (shrink when invalid)

```java
public int longest(int[] arr) {
    int left = 0, ans = 0;
    // state: sum / frequency map / count ...

    for (int right = 0; right < arr.length; right++) {
        // 1. add arr[right] to state

        // 2. shrink while window is invalid
        while (/* window is invalid */) {
            // remove arr[left] from state
            left++;
        }

        // 3. window [left, right] is valid -> update answer
        ans = Math.max(ans, right - left + 1);
    }
    return ans;
}
```

### 5.2 Shortest window (shrink while valid)

```java
public int shortest(int[] arr, int target) {
    int left = 0, sum = 0;
    int ans = Integer.MAX_VALUE;

    for (int right = 0; right < arr.length; right++) {
        // 1. add arr[right] to state
        sum += arr[right];

        // 2. while window is valid, record and shrink
        while (sum >= target) {
            ans = Math.min(ans, right - left + 1);
            sum -= arr[left];   // remove arr[left] from state
            left++;
        }
    }
    return ans == Integer.MAX_VALUE ? 0 : ans;
}
```

### 5.3 Counting subarrays ("at most K" trick)

```java
// number of subarrays satisfying "at most K"
public int atMost(int[] arr, int k) {
    int left = 0, count = 0;

    for (int right = 0; right < arr.length; right++) {
        // add arr[right] to state

        while (/* window is invalid for "at most K" */) {
            // remove arr[left] from state
            left++;
        }

        // all subarrays ending at 'right' are valid
        count += right - left + 1;
    }
    return count;
}

// exactly K = atMost(K) - atMost(K - 1)
int exactlyK = atMost(arr, k) - atMost(arr, k - 1);
```

### 5.4 Using a HashMap as state (frequency window)

```java
Map<Character, Integer> map = new HashMap<>();
int left = 0, ans = 0;

for (int right = 0; right < s.length(); right++) {
    char c = s.charAt(right);
    map.put(c, map.getOrDefault(c, 0) + 1);       // add

    while (/* invalid, e.g. map.size() > k */) {
        char l = s.charAt(left);
        map.put(l, map.get(l) - 1);               // remove
        if (map.get(l) == 0) map.remove(l);       // important: keep size accurate
        left++;
    }

    ans = Math.max(ans, right - left + 1);
}
```

---

## 6. Pattern Types

| # | Pattern | Idea | Example |
|---|---|---|---|
| 1 | Sum based | Running sum vs target | Min Size Subarray Sum |
| 2 | Distinct / unique characters | Hashmap or set of counts | Longest Substring Without Repeating |
| 3 | At most K distinct | Shrink when distinct > K | Fruit Into Baskets |
| 4 | Replace / flip budget | Shrink when changes needed > K | Max Consecutive Ones III |
| 5 | Minimum window (cover a pattern) | Need-vs-have counters | Minimum Window Substring |
| 6 | Count subarrays | `right - left + 1` per step | Subarray Product Less Than K |
| 7 | Exactly K | atMost(K) - atMost(K-1) | Subarrays with K Different Integers |
| 8 | Delete/skip one element | Allow one violation | Longest Subarray of 1s After Deleting One |
| 9 | Reverse thinking | Longest middle = total - target | Min Operations to Reduce X to Zero |
| 10 | Monotonic deque (negatives) | Deque + prefix sums | Shortest Subarray with Sum at Least K |

---

## 7. Common Mistakes

- Using `if` instead of `while` for shrinking.
- Forgetting to remove `arr[left]` from the state before `left++`.
- Updating the answer **before** the window becomes valid.
- Not deleting a key from the map when its count reaches 0 (breaks distinct count).
- Applying the technique to arrays with negative numbers for sum problems.
- Off-by-one in window length: it is `right - left + 1`.

---

## 8. Complexity

- **Time:** O(N). Each element enters once (`right`) and leaves at most once (`left`).
- **Space:** O(1) for sum/counters, O(K) or O(alphabet) for maps.

---

## 9. My Solved Questions

> Add your code files/links next to each entry once done.

| # | Problem | Type | Platform | Link | My Solution |
|---|---|---|---|---|---|
| 1 | Minimum Size Subarray Sum (LC 209) | **Variable** (shortest) | LeetCode | https://leetcode.com/problems/minimum-size-subarray-sum/ | `./solutions/209.cpp` |
| 2 | Max Sum Subarray of Size K | Fixed (warm-up) | GeeksforGeeks | https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1 | `./solutions/max_sum_k.cpp` |
| 3 | Maximum Sum of Distinct Subarrays With Length K (LC 2461) | Fixed + distinct set | LeetCode | https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/ | `./solutions/2461.cpp` |

**Note:** Problems 2 and 3 are **fixed-size** windows (length `k` is given). They are the perfect foundation, and 2461 adds a hashmap/set, which is exactly the state-tracking skill needed for variable windows. Problem 1 is the true variable-size one.

---

## 10. Problem List by Pattern

Legend: 🟢 Easy / Basic  🟡 Medium  🔴 Hard  |  🔒 = LeetCode Premium

### A. Sum-Based Windows
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [x] | Minimum Size Subarray Sum (209) | 🟡 | LeetCode | https://leetcode.com/problems/minimum-size-subarray-sum/ |
| [ ] | Longest Sub-Array with Sum K | 🟢 | GFG | https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1 |
| [ ] | Smallest Subarray with Sum Greater than X | 🟢 | GFG | https://www.geeksforgeeks.org/problems/smallest-subarray-with-sum-greater-than-x5651/1 |
| [ ] | Maximum Erasure Value (1695) | 🟡 | LeetCode | https://leetcode.com/problems/maximum-erasure-value/ |
| [ ] | Minimum Operations to Reduce X to Zero (1658) | 🟡 | LeetCode | https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/ |
| [ ] | Books | 🟡 | Codeforces | https://codeforces.com/problemset/problem/279/B |
| [ ] | Shortest Subarray with Sum at Least K (862) | 🔴 | LeetCode | https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/ |

### B. Distinct / Unique Characters
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Longest Substring Without Repeating Characters (3) | 🟡 | LeetCode | https://leetcode.com/problems/longest-substring-without-repeating-characters/ |
| [ ] | Playlist | 🟢 | CSES | https://cses.fi/problemset/task/1141 |
| [ ] | Longest K Unique Characters Substring | 🟡 | GFG | https://www.geeksforgeeks.org/problems/longest-k-unique-characters-substring0853/1 |
| [ ] | Longest Substring with At Most K Distinct Characters (340) 🔒 | 🟡 | LeetCode | https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/ |
| [ ] | Longest Substring with At Most Two Distinct Characters (159) 🔒 | 🟡 | LeetCode | https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/ |
| [ ] | Fruit Into Baskets (904) | 🟡 | LeetCode | https://leetcode.com/problems/fruit-into-baskets/ |
| [ ] | Approximating a Constant Range | 🟡 | Codeforces | https://codeforces.com/problemset/problem/602/B |
| [ ] | Maximum Length Substring With Two Occurrences (3090) | 🟢 | LeetCode | https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/ |
| [ ] | Length of Longest Subarray With at Most K Frequency (2958) | 🟡 | LeetCode | https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/ |

### C. Replacement / Flip Budget
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Max Consecutive Ones III (1004) | 🟡 | LeetCode | https://leetcode.com/problems/max-consecutive-ones-iii/ |
| [ ] | Longest Repeating Character Replacement (424) | 🟡 | LeetCode | https://leetcode.com/problems/longest-repeating-character-replacement/ |
| [ ] | Maximize the Confusion of an Exam (2024) | 🟡 | LeetCode | https://leetcode.com/problems/maximize-the-confusion-of-an-exam/ |
| [ ] | Frequency of the Most Frequent Element (1838) | 🟡 | LeetCode | https://leetcode.com/problems/frequency-of-the-most-frequent-element/ |
| [ ] | Longest Subarray of 1's After Deleting One Element (1493) | 🟡 | LeetCode | https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/ |
| [ ] | Replace the Substring for Balanced String (1234) | 🟡 | LeetCode | https://leetcode.com/problems/replace-the-substring-for-balanced-string/ |

### D. Minimum Window / Cover a Pattern
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Minimum Window Substring (76) | 🔴 | LeetCode | https://leetcode.com/problems/minimum-window-substring/ |
| [ ] | Smallest Window Containing All Characters of Another String | 🟡 | GFG | https://www.geeksforgeeks.org/problems/smallest-window-in-a-string-containing-all-the-characters-of-another-string-1587115621/1 |
| [ ] | Number of Substrings Containing All Three Characters (1358) | 🟡 | LeetCode | https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/ |
| [ ] | Count Complete Subarrays in an Array (2799) | 🟡 | LeetCode | https://leetcode.com/problems/count-complete-subarrays-in-an-array/ |

### E. Counting Subarrays
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Subarray Product Less Than K (713) | 🟡 | LeetCode | https://leetcode.com/problems/subarray-product-less-than-k/ |
| [ ] | Count Subarrays With Score Less Than K (2302) | 🔴 | LeetCode | https://leetcode.com/problems/count-subarrays-with-score-less-than-k/ |
| [ ] | Binary Subarrays With Sum (930) | 🟡 | LeetCode | https://leetcode.com/problems/binary-subarrays-with-sum/ |
| [ ] | Count Number of Nice Subarrays (1248) | 🟡 | LeetCode | https://leetcode.com/problems/count-number-of-nice-subarrays/ |
| [ ] | Distinct Values Subarrays | 🟡 | CSES | https://cses.fi/problemset/task/3420 |

### F. Exactly K (atMost(K) - atMost(K-1))
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Subarrays with K Different Integers (992) | 🔴 | LeetCode | https://leetcode.com/problems/subarrays-with-k-different-integers/ |
| [ ] | Count Number of Nice Subarrays (1248) | 🟡 | LeetCode | https://leetcode.com/problems/count-number-of-nice-subarrays/ |

### G. Advanced
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [ ] | Longest Nice Subarray (2401) | 🟡 | LeetCode | https://leetcode.com/problems/longest-nice-subarray/ |
| [ ] | Longest Substring with At Least K Repeating Characters (395) | 🟡 | LeetCode | https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/ |
| [ ] | Shortest Subarray with Sum at Least K (862) | 🔴 | LeetCode | https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/ |

### H. Fixed-Size Warm-ups (build the foundation first)
| Done | Problem | Level | Platform | Link |
|---|---|---|---|---|
| [x] | Max Sum Subarray of Size K | 🟢 | GFG | https://www.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1 |
| [ ] | Maximum Average Subarray I (643) | 🟢 | LeetCode | https://leetcode.com/problems/maximum-average-subarray-i/ |
| [x] | Max Sum of Distinct Subarrays With Length K (2461) | 🟡 | LeetCode | https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/ |
| [ ] | Maximum Number of Vowels in a Substring of Given Length (1456) | 🟡 | LeetCode | https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/ |
| [ ] | Maximum Points You Can Obtain from Cards (1423) | 🟡 | LeetCode | https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/ |
| [ ] | Find All Anagrams in a String (438) | 🟡 | LeetCode | https://leetcode.com/problems/find-all-anagrams-in-a-string/ |
| [ ] | Permutation in String (567) | 🟡 | LeetCode | https://leetcode.com/problems/permutation-in-string/ |
| [ ] | Sliding Window Maximum (239) | 🔴 | LeetCode | https://leetcode.com/problems/sliding-window-maximum/ |

---

## 11. Must-Master Top 15

If you only have time for a few, solve these in order. They cover every core pattern.

1. Minimum Size Subarray Sum (209) - shortest window
2. Longest Substring Without Repeating Characters (3) - longest window + set/map
3. Fruit Into Baskets (904) - at most K distinct
4. Max Consecutive Ones III (1004) - flip budget
5. Longest Repeating Character Replacement (424) - max-frequency trick
6. Longest Subarray of 1's After Deleting One Element (1493)
7. Maximum Erasure Value (1695)
8. Subarray Product Less Than K (713) - counting
9. Binary Subarrays With Sum (930) - atMost trick
10. Count Number of Nice Subarrays (1248)
11. Number of Substrings Containing All Three Characters (1358)
12. Minimum Operations to Reduce X to Zero (1658) - reverse thinking
13. Minimum Window Substring (76) - the classic
14. Subarrays with K Different Integers (992) - exactly K
15. Shortest Subarray with Sum at Least K (862) - negatives + deque

---

## 12. Progress Tracker

- [x] Fixed-size basics (Max Sum Subarray of Size K, LC 2461)
- [x] Variable size - shortest window (LC 209)
- [ ] Variable size - longest window
- [ ] At most K distinct
- [ ] Flip / replace budget
- [ ] Minimum window substring
- [ ] Counting subarrays
- [ ] Exactly K trick
- [ ] Deque variant (negatives)

**Solved:** 3 / 40+

---

*Tip: Some platform URLs (especially GFG) can change over time. If a link breaks, search the problem name on the platform.*