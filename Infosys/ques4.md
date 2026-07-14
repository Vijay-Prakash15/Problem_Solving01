Maximum Consecutive Vacation Days

Difficulty: Medium

Problem Statement

Andy wants to take a vacation during the next N days, numbered from 1 to N.

He already has M obligations scheduled on specific days. The i-th obligation occurs on day D[i].

Andy can cancel at most K obligations.

After canceling at most K obligations, determine the maximum number of consecutive vacation days Andy can take.

Return the maximum possible length of one continuous vacation.

Example 1
Input
N = 20
M = 5
K = 2

D = [3,8,12,15,18]
Output
11
Explanation

Cancel obligations on days 8 and 12.

Remaining obligations:

3 15 18

Vacation interval:

4 5 6 7 8 9 10 11 12 13

Length = 10? Wait, day 14 is also free.

Actually,

4 5 6 7 8 9 10 11 12 13 14

Length = 11.

So the optimal answer depends on which obligations are canceled. The idea is to choose up to K obligations to maximize one continuous free interval.

Example 2
N = 10
M = 3
K = 0

D = [2,5,8]

Output

2

Vacation intervals

1
3 4
6 7
9 10

Maximum = 2

Example 3
N = 10
M = 3
K = 1

D = [2,5,8]

Cancel day 5.

Remaining obligations

2 8

Vacation

3 4 5 6 7

Answer

5
Constraints
1 <= N <= 10^9
0 <= M <= 2 × 10^5
0 <= K <= M
1 <= D[i] <= N
All obligation days are distinct.
Expected Approach

Because

N = 10^9

you cannot create an array of size N.

Instead,

Sort the obligation days.
Use Sliding Window (Two Pointers) over the obligation days.
Maintain a window containing at most K obligations.
Compute the vacation length between the obligations just outside the window.
Complexity
Time: O(M log M) (sorting) or O(M) if already sorted.
Space: O(1).