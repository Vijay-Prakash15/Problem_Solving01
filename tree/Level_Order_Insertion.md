# Level Order Insertion Using Queue (Java)

## 1. Introduction

Level Order Insertion is a method of creating a Binary Tree level by level, from left to right.

In this method, we use a **Queue (FIFO - First In, First Out)** to insert nodes.

### Working
1. Create the root node.
2. Insert the root into the Queue.
3. Remove the front node using `poll()`.
4. Take input for its left child.
5. Take input for its right child.
6. If the input is not `-1`, create a new node and add it to the Queue.
7. Repeat until the Queue becomes empty.

**Note:** We use `-1` to represent NULL (no child).

## 2. Node Class

```java
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
```

### Explanation

- `data`: Stores the value of the node.
- `left`: Stores the reference of the left child.
- `right`: Stores the reference of the right child.
- `Node(int data)`: Constructor used to create a new node.

## 3. Complete Java Code

```java
import java.util.*;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Main {

    static Scanner sc = new Scanner(System.in);

    public static Node createTree() {

        System.out.println("Enter root data:");
        int val = sc.nextInt();

        if (val == -1) {
            return null;
        }

        Node root = new Node(val);

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            Node curr = q.poll();

            // Create Left Child
            System.out.println("Enter left child of " + curr.data);
            int leftVal = sc.nextInt();

            if (leftVal != -1) {
                curr.left = new Node(leftVal);
                q.add(curr.left);
            }

            // Create Right Child
            System.out.println("Enter right child of " + curr.data);
            int rightVal = sc.nextInt();

            if (rightVal != -1) {
                curr.right = new Node(rightVal);
                q.add(curr.right);
            }
        }

        return root;
    }

    public static void main(String[] args) {

        Node root = createTree();

    }
}
```

## 4. Input Example

```text
1 2 3 -1 4 5 -1 -1 -1 -1 -1
```

### Input Explanation

| Input | Meaning |
|---|---|
| 1 | Root Node |
| 2 | Left child of 1 |
| 3 | Right child of 1 |
| -1 | Left child of 2 is NULL |
| 4 | Right child of 2 |
| 5 | Left child of 3 |
| -1 | Right child of 3 is NULL |
| -1 | Left child of 4 is NULL |
| -1 | Right child of 4 is NULL |
| -1 | Left child of 5 is NULL |
| -1 | Right child of 5 is NULL |

## 5. Tree Diagram

```text
              1
            /   \
           2     3
            \   /
             4 5
```

## 6. Step-by-Step Dry Run

### Step 1: Create Root Node

Input: `1`

```java
Node root = new Node(1);
q.add(root);
```

Tree:

```text
       1
```

Queue:

```text
[1]
```

### Step 2: Process Node 1

```java
Node curr = q.poll();
```

Node 1 is removed from the Queue.

Input:
- Left child = 2
- Right child = 3

Tree:

```text
       1
      / \
     2   3
```

Queue:

```text
[2, 3]
```

### Step 3: Process Node 2

Node 2 is removed from the Queue.

Input:
- Left child = -1 (NULL)
- Right child = 4

Tree:

```text
       1
      / \
     2   3
      \
       4
```

Queue:

```text
[3, 4]
```

### Step 4: Process Node 3

Node 3 is removed from the Queue.

Input:
- Left child = 5
- Right child = -1 (NULL)

Tree:

```text
       1
      / \
     2   3
      \  /
       4 5
```

Queue:

```text
[4, 5]
```

### Step 5: Process Node 4

Both children are NULL.

Input:

```text
-1 -1
```

Queue:

```text
[5]
```

### Step 6: Process Node 5

Both children are NULL.

Input:

```text
-1 -1
```

Queue:

```text
[]
```

Now the Queue is empty, so the while loop terminates.

## 7. Complete Queue Dry Run

| Step | Current Node | Left Input | Right Input | Queue After Processing |
|---|---:|---:|---:|---|
| 1 | 1 | 2 | 3 | [2, 3] |
| 2 | 2 | -1 | 4 | [3, 4] |
| 3 | 3 | 5 | -1 | [4, 5] |
| 4 | 4 | -1 | -1 | [5] |
| 5 | 5 | -1 | -1 | [] |

## 8. Important Queue Methods

We use Java's Queue interface with LinkedList.

```java
Queue<Node> q = new LinkedList<>();
```

| Method | Meaning |
|---|---|
| `q.add(node)` | Insert a node into the Queue. |
| `q.poll()` | Remove and return the front node. |
| `q.peek()` | Return the front node without removing it. |
| `q.isEmpty()` | Check whether the Queue is empty. |
| `q.size()` | Return the number of elements. |

### Remember

- `add()` → Insert
- `poll()` → Remove
- `peek()` → Check front element

## 9. Understanding Important Logic

### A. Why do we use Queue?

Queue follows FIFO (First In, First Out).

Therefore, nodes are processed in the same order in which they are inserted.

### B. Why do we use While Loop?

```java
while (!q.isEmpty()) {
    Node curr = q.poll();
}
```

We continue processing nodes until the Queue becomes empty.

### C. Why do we check -1?

```java
if (leftVal != -1) {
    curr.left = new Node(leftVal);
    q.add(curr.left);
}
```

If the input is `-1`, we do not create a node.

Otherwise:
1. Create a new node.
2. Connect it to the parent.
3. Add it to the Queue for further processing.

## 10. Difference Between Method 2 and Method 3

| Feature | Method 2 | Method 3 |
|---|---|---|
| Approach | Recursive | Iterative |
| Data Structure | Call Stack | Queue |
| Creation Order | Root → Left → Right | Level by Level |
| Processing | Depth First | Breadth First |
| NULL Representation | -1 | -1 |
| Main Logic | Recursive calls | Queue operations |

**Important:** Method 2 uses Preorder input, whereas Method 3 uses Level Order input. Their input sequences are different.

## 11. Time and Space Complexity

Let N = Total number of actual nodes and W = Maximum width of the tree.

| Complexity | Value | Reason |
|---|---|---|
| Time Complexity | O(N) | Every node is processed once. |
| Auxiliary Space | O(W) | Queue stores nodes waiting to be processed. |
| Worst-case Space | O(N) | Maximum tree width can be proportional to N. |

## 12. Important Interview Questions

**Q1. What is Level Order Insertion?**

Level Order Insertion is the process of creating a Binary Tree level by level from left to right using a Queue.

**Q2. Why do we use Queue instead of Stack?**

Because Queue follows FIFO, which helps process nodes level by level.

**Q3. What is FIFO?**

FIFO means First In, First Out. The element inserted first is removed first.

**Q4. What is the purpose of poll()?**

The `poll()` method removes and returns the front element of the Queue.

**Q5. What happens when the input is -1?**

No new node is created, and nothing is added to the Queue.

**Q6. When does the while loop stop?**

When the Queue becomes empty.

**Q7. Difference between Level Order Insertion and Level Order Traversal?**

- Insertion constructs a Binary Tree using user input.
- Traversal visits and prints nodes of an already constructed Binary Tree.

## 13. Quick Revision

```java
Queue<Node> q = new LinkedList<>();

q.add(root);

while (!q.isEmpty()) {

    Node curr = q.poll();

    int leftVal = sc.nextInt();

    if (leftVal != -1) {
        curr.left = new Node(leftVal);
        q.add(curr.left);
    }

    int rightVal = sc.nextInt();

    if (rightVal != -1) {
        curr.right = new Node(rightVal);
        q.add(curr.right);
    }
}
```

### Golden Rule

**Queue → FIFO → Level by Level → Left to Right**