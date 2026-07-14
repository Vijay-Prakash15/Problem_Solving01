Maximum Score Wherever (LeetCode Style)

Difficulty: Medium-Hard

Problem Statement

You are given an integer array a of length N.

You may choose any subsequence of the array while maintaining the original order of the elements. (You can pick or skip each element.)

The selected elements are called collected items.

A trigger occurs at every:

K-th collected item
2K-th collected item
3K-th collected item
...

Whenever a collected item is a trigger, the very next collected item (if one exists) earns double its value.

Your goal is to choose a subsequence that maximizes the total score.

Return the maximum possible score.

Notes
You may skip any number of elements.
The order of picked elements must remain the same as in the original array.
If a trigger is the last collected item, no element follows it, so no bonus is applied.
A bonus is applied only once to the immediate next collected element.

Example 1
Input
N = 3
K = 1

a = [10,20,30]
Output
110
Explanation

Since K = 1, every collected item becomes a trigger.

Collect all elements.

Collected Order	Value	Trigger?	Earn
1	10	Yes	10
2	20	Double	40
3	30	Double	60

Total

10 + 40 + 60 = 110
Example 2
Input
N = 5
K = 2

a = [10,20,30,40,50]
Output
230
Explanation

Collect every element.

Collected Order	Value	Trigger?	Earn
1	10	No	10
2	20	Yes	20
3	30	Double	60
4	40	Yes	40
5	50	Double	100

Total

10 + 20 + 60 + 40 + 100 = 230
Example 3
Input
N = 5
K = 2

a = [1,100,2,1000,3]
Output
2104
Explanation

Instead of collecting every element, skip 2.

Chosen subsequence

[1,100,1000,3]

Collected order becomes

Collected Order	Value	Trigger?	Earn
1	1	No	1
2	100	Yes	100
3	1000	Double	2000
4	3	Yes	3

Total

1 + 100 + 2000 + 3 = 2104

If 2 had been collected, it would have been doubled instead of 1000, producing a much smaller score.

Example 4
Input
N = 7
K = 3

a = [5,8,2,10,7,20,15]
Output
85
Explanation

Collect every element.

Collected Order	Value	Trigger?	Earn
1	5	No	5
2	8	No	8
3	2	Yes	2
4	10	Double	20
5	7	No	7
6	20	Yes	20
7	15	Double	30

Total

5 + 8 + 2 + 20 + 7 + 20 + 30 = 92
Constraints
1 ≤ N ≤ 2 × 10^5
1 ≤ K ≤ N
1 ≤ a[i] ≤ 10^9
Function Signature
Java
public long maximumScore(int[] nums, int K)
Important Observation

The trigger depends on the number of collected elements, not on the array index.

For every element, you have two choices:

Pick it
It becomes the next collected item.
It may receive a double bonus if it immediately follows a trigger.
Skip it
It is ignored.
The collected count does not change.

This pick/skip decision is why the problem is naturally solved using Dynamic Programming (DP).