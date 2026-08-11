Number of Decodings of Digit String

You are given a string of digits s.

You need to find the number of ways to partition the string into valid chunks, where each chunk represents a decoded symbol.

A chunk is considered valid if it satisfies one of the following conditions:

It is a single digit from "1" to "9".
It is a two-digit string from "10" to "26" that represents an even number.
Important Rules
"0" is invalid.
"04" is invalid because it has a leading zero.
Two-digit odd numbers are invalid.
"11" ❌
"13" ❌
"21" ❌
"23" ❌
Two-digit even numbers from 10 to 26 are valid:
"10" ✅
"12" ✅
"14" ✅
"16" ✅
"18" ✅
"20" ✅
"22" ✅
"24" ✅
"26" ✅

Return the number of valid decodings modulo 10^9 + 7.

Input Format

The first line contains a string s, consisting only of digits.

Output Format

Print one integer — the number of valid ways to decode the string modulo:

1000000007
Test Case 1
Input
12
Output
2
Explanation

Two ways:

1 | 2
12

Both are valid.

Test Case 2
Input
11
Output
1

Explanation:

1 | 1

is valid.

But:

11

is invalid because 11 is odd.

Test Case 3
Input
14
Output
2

Ways:

1 | 4
14

14 is even and between 10 and 26, so both are valid.

Test Case 4
Input
10
Output
1

Only:

10

is valid.

0 cannot be used as a single digit.

Test Case 5
Input
20
Output
1

Only:

20

is valid.

Test Case 6
Input
226
Output
3

Valid partitions:

2 | 2 | 6
22 | 6
2 | 26

So answer = 3.

Test Case 7
Input
1212
Output
4

Valid partitions:

1 | 2 | 1 | 2
12 | 1 | 2
1 | 2 | 12
12 | 12

So answer = 4.

One important observation

This is basically a DP problem.

At every position, you have at most two choices:

Take 1 digit
OR
Take 2 digits (if valid)

So your thinking should be something like:

dp[i] = number of ways to decode first i characters

and check:

single digit valid?
        ↓
      dp[i-1]

two digits valid?
        ↓
      dp[i-2]

Target complexity: O(n) time and O(n) or O(1) space.