Pair Sum Divisible by K

Difficulty: Medium

Topics: Array, Hashing, Greedy, Modulo Arithmetic

Problem Statement

You are given an integer array nums of size n and an integer k.

A pair (i, j) is considered valid if:

i < j
Each element can belong to at most one pair
(nums[i] + nums[j]) % k == 0

Return the maximum number of valid pairs that can be formed.

Example 1
Input:
nums = [2,4,6,8]
k = 2

Output:
2

Explanation:

Possible pairs

(2,4) -> 6 divisible by 2

(6,8) -> 14 divisible by 2

Maximum pairs = 2
Example 2
Input:
nums = [1,2,3,4,5,6]
k = 5

Output:
3

Explanation:

Possible pairs

(1,4) = 5

(2,3) = 5

(5,6) = 11

All sums are divisible by 5.

Answer = 3
Example 3
Input:
nums = [1,2,3,4]
k = 3

Output:
2

Explanation:

(1,2)=3

(3,4)=7

Both are divisible by 3.
Constraints
1 <= nums.length <= 2 * 10^5

1 <= nums[i] <= 10^9

1 <= k <= 10^9
LeetCode Style Function
class Solution {

    public int maxPairsDivisibleByK(int[] nums, int k) {

    }

}
Optimal Idea

Suppose

num % k = r

Then it needs

(k-r)%k

to become divisible by k.

Example

k = 5

1 needs 4

2 needs 3

3 needs 2

4 needs 1

0 needs 0

Maintain frequency of remainders.