Paint Houses Within Budget

Difficulty: Medium

Problem Statement

There are N houses arranged in a straight line and C available colors.

The cost of painting the i-th house with the j-th color is given by cost[i][j].

You must paint all houses according to the following rules:

Every house must be painted exactly one color.
No two adjacent houses can have the same color.
The total painting cost must not exceed the given budget B.

Return the minimum total painting cost. If it is impossible to paint all houses within the budget, return -1.

Example 1

Input

N = 3
C = 3
B = 20

cost =
[
 [1,5,3],
 [2,9,4],
 [3,1,7]
]

Output

6

Explanation

Choose colors:

House 1 → Color 1 (Cost = 1)
House 2 → Color 3 (Cost = 4)
House 3 → Color 2 (Cost = 1)

Adjacent houses have different colors.

Total cost:

1 + 4 + 1 = 6

Since 6 ≤ 20, the answer is 6.

Example 2

Input

N = 2
C = 2
B = 4

cost =
[
 [5,6],
 [7,8]
]

Output

-1

Explanation

The minimum possible painting cost is 12, which exceeds the budget.

Therefore, the answer is -1.

Constraints
1 <= N <= 1000
2 <= C <= 100
1 <= B <= 10^9
1 <= cost[i][j] <= 10^5
Input Format
N
C
B
cost[0][0] cost[0][1] ... cost[0][C-1]
cost[1][0] cost[1][1] ... cost[1][C-1]
...
cost[N-1][0] cost[N-1][1] ... cost[N-1][C-1]
Output Format
Print the minimum painting cost if it is ≤ B.
Otherwise, print -1.
Function Signature
Java
public int minimumPaintingCost(int[][] cost, int B)
Approach Hint

Define:

dp[i][j] = Minimum cost to paint houses 0...i
           where house i is painted with color j.

Transition:

dp[i][j] = cost[i][j] +
           min(dp[i-1][k]) for all k != j

Final answer:

ans = min(dp[N-1][j])

if ans <= B
    return ans
else
    return -1


Similar Problems
LeetCode 256 – Paint House (3 colors)
LeetCode 265 – Paint House II (K colors)

The only additional condition here is the budget check: after computing the minimum painting cost, return it only if it does not exceed B; otherwise return -1.