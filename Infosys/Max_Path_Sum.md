Maximum Sum Path in a Grid with Restricted Right Moves

Difficulty: Medium

Topics: Dynamic Programming, Grid, Recursion

Problem Statement

You are given a rows × cols matrix of integers.

Your task is to move from the top-left cell (0, 0) to the bottom-right cell (rows - 1, cols - 1) while collecting the values of the cells visited.

At every step, you may move:

Right: (i, j) → (i, j + 1)
Down: (i, j) → (i + 1, j)
Movement Constraints
You can move Down from any cell.
You can move Right only if the value of the current cell is strictly less than the value of the cell immediately to its right.

That is, you may move from (i, j) to (i, j + 1) only when:

grid[i][j] < grid[i][j + 1]
Objective

Find the maximum possible sum of all cell values along a valid path from the starting cell to the destination, including both the starting and ending cells.

If no valid path exists, return -1.

Function Signature (LeetCode Style)
class Solution {
    public int maximumPathSum(int[][] grid) {

    }
}
Example 1
Input:
grid = [
  [1, 3, 2],
  [4, 5, 6],
  [7, 8, 9]
]

Output:
33
Explanation

One valid path is:

1 → 4 → 7 → 8 → 9

Sum:

1 + 4 + 7 + 8 + 9 = 29

A better path is:

1 → 3 → 5 → 6 → 9

Sum:

1 + 3 + 5 + 6 + 9 = 24

The answer is the maximum sum among all valid paths.

Example 2
Input:
grid = [
  [5, 4],
  [3, 2]
]

Output:
10
Explanation

Right move from 5 to 4 is not allowed because:

5 < 4  ❌

Only path:

5 → 3 → 2

Sum:

10
Example 3
Input:
grid = [
  [5, 4],
  [1, 0]
]

Output:
-1
Explanation
Right move from 5 to 4 is invalid.
Down move to 1 is allowed.
From 1, neither moving right nor reaching the destination is possible.

Hence, no valid path exists.

Constraints
1 <= rows, cols <= 500

-10^5 <= grid[i][j] <= 10^5
Expected Complexity
Time: O(rows × cols)
Space: O(rows × cols) (or optimized to O(cols))

This is the problem statement rewritten in a clean LeetCode-style format suitable for interview practice or coding platforms.