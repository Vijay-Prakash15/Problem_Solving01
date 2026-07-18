This problem is a variation of the famous "Two City Scheduling" problem (LeetCode 1029). The only difference is that the cost of going to City B is modified.

Step 1: Understand the cost

There are 2N employees.

Exactly

N employees → City A
N employees → City B

For every employee,

Cost to City A
CostA=A[i]
Cost to City B

Instead of directly using B[i], the company says the employee first goes to a transit hub.

So,

CostB=min(A[i],B[i])+B[i]

This means:

if A[i] < B[i]
employee first spends A[i]
then B[i]
total = A[i]+B[i]
if B[i] <= A[i]
employee first spends B[i]
then again B[i]
total = 2*B[i]

So actually

CostB = min(A[i],B[i]) + B[i]
Step 2: Example

Suppose

N = 2

A = [10,30,50,20]
B = [5,15,25,10]

There are 4 employees.

Let's calculate City B cost.

Employee	A	B	City B Cost = min(A,B)+B
1	10	5	5+5 =10
2	30	15	15+15=30
3	50	25	25+25=50
4	20	10	10+10=20

Now compare

Employee	City A	City B
1	10	10
2	30	30
3	50	50
4	20	20

Here both costs are equal.

Need exactly

2 employees to A
2 employees to B

Any assignment gives

10+30+50+20=110

So according to the formula above, the sample output would be 110, not 70.

There is a problem with the sample

The sample says

Output
70

But with the stated formula

CostB = min(A[i],B[i]) + B[i]

the answer becomes

110

So the problem statement and sample output are inconsistent.

Either

the formula is wrong

or

the sample output is wrong.
Another example (where costs differ)

Suppose

N=2

A=[100,40,30,90]

B=[20,50,80,10]

City B costs

Employee	A	B	City B
1	100	20	40
2	40	50	90
3	30	80	110
4	90	10	20

Now

Employee	A	B
1	100	40
2	40	90
3	30	110
4	90	20

We need

2 employees in A

2 employees in B

One optimal assignment is

Employee 1 -> B =40
Employee 2 -> A =40
Employee 3 -> A =30
Employee 4 -> B =20

Total =130
How do we solve it?

This is exactly the same idea as Two City Scheduling.

First compute

cityBCost = min(A[i],B[i]) + B[i]

Now each employee has

A Cost
B Cost

Initially assume everyone goes to City A.

Total

sum(A)

If we move employee i to City B,

extra cost is

delta = cityBCost - A[i]

If delta is

negative → cheaper to send to B
positive → cheaper to send to A

Sort employees by

delta = cityBCost - A[i]

Send the first N employees (smallest deltas) to B.

Everyone else stays in A.

Time Complexity

O(N log N)
Similar question on coding platforms

The closest problem is:

LeetCode 1029 – Two City Scheduling

Difference:

Original

City A cost = A[i]
City B cost = B[i]

This problem

City A cost = A[i]
City B cost = min(A[i],B[i]) + B[i]

The greedy solution is exactly the same after replacing the City B cost with the modified formula.

Conclusion

The algorithm is the same as Two City Scheduling:

Compute costB = min(A[i], B[i]) + B[i].
Compute delta = costB - A[i].
Sort by delta.
Send the N employees with the smallest delta values to City B.
Send the remaining N employees to City A.

However, the sample input/output you posted is inconsistent with the stated formula. Using the given formula, the sample answer should be 110, not 70. This strongly suggests there is a typo in either the problem statement or the sample output.