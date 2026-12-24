# Method 4: Binary Search Tree (BST) Insertion in Java

## 1. What is a Binary Search Tree (BST)?

A Binary Search Tree (BST) is a special type of Binary Tree in which every node follows these rules:

1. All values in the left subtree are smaller than the root node.
2. All values in the right subtree are greater than the root node.
3. Both left and right subtrees must also follow the BST property.

**BST Property:**

- Left Child < Root
- Right Child > Root

**Note:** In this implementation, duplicate values are not inserted.

## 2. BST Diagram

Suppose we insert the following values:

```text
50, 30, 70, 20, 40, 60, 80
```

The resulting BST will be:

```text
                 50
               /    \
             30      70
            /  \    /  \
           20  40  60  80
```

## 3. Node Class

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

| Variable | Meaning |
|---|---|
| `data` | Stores the value of the node. |
| `left` | Reference to the left child. |
| `right` | Reference to the right child. |
| `Node(int data)` | Constructor used to create a new node. |

## 4. BST Insertion Using Recursion

```java
public static Node insert(Node root, int val) {

    // Base Case
    if (root == null) {
        return new Node(val);
    }

    // Insert into Left Subtree
    if (val < root.data) {
        root.left = insert(root.left, val);
    }

    // Insert into Right Subtree
    else if (val > root.data) {
        root.right = insert(root.right, val);
    }

    // Duplicate values are ignored

    return root;
}
```

### Explanation

**Step 1: Base Case**

```java
if (root == null) {
    return new Node(val);
}
```

If the current position is empty, create a new node and return it.

**Step 2: Check Left Condition**

```java
if (val < root.data) {
    root.left = insert(root.left, val);
}
```

If the new value is smaller than the current node, recursively insert it into the left subtree.

**Step 3: Check Right Condition**

```java
else if (val > root.data) {
    root.right = insert(root.right, val);
}
```

If the new value is greater than the current node, recursively insert it into the right subtree.

**Step 4: Return Root**

```java
return root;
```

Return the current root after completing the insertion.

## 5. Complete Java Code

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

    public static Node insert(Node root, int val) {

        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        }

        else if (val > root.data) {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node root = null;

        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();

        System.out.println("Enter BST values:");

        for (int i = 0; i < n; i++) {

            int val = sc.nextInt();

            root = insert(root, val);
        }

        System.out.println("BST Created Successfully");
    }
}
```

## 6. Input and Output Example

### Input

```text
7
50 30 70 20 40 60 80
```

### Output Tree

```text
                 50
               /    \
             30      70
            /  \    /  \
           20  40  60  80
```

## 7. Step-by-Step Dry Run

Input:

```text
50 30 70 20 40 60 80
```

### Step 1: Insert 50

Initially, root is null.

```java
root = insert(null, 50);
```

A new node containing 50 is created.

```text
       50
```

### Step 2: Insert 30

Compare:

```text
30 < 50
```

Move left and insert 30.

```text
       50
      /
     30
```

### Step 3: Insert 70

Compare:

```text
70 > 50
```

Move right and insert 70.

```text
       50
      /  \
     30   70
```

### Step 4: Insert 20

Comparisons:

```text
20 < 50
20 < 30
```

Move left twice and insert 20.

```text
       50
      /
     30
    /
   20
```

### Step 5: Insert 40

Comparisons:

```text
40 < 50
40 > 30
```

Move left, then right.

```text
       50
      /
     30
    /  \
   20  40
```

### Step 6: Insert 60

Comparisons:

```text
60 > 50
60 < 70
```

Move right, then left.

```text
       50
      /  \
     30   70
    / \   /
   20 40 60
```

### Step 7: Insert 80

Comparisons:

```text
80 > 50
80 > 70
```

Move right twice and insert 80.

Final BST:

```text
                 50
               /    \
             30      70
            /  \    /  \
           20  40  60  80
```

## 8. Understanding Recursion in BST

Consider:

```java
root.left = insert(root.left, val);
```

This statement does two things:

1. Recursively searches for an empty position in the left subtree.
2. Connects the returned node to the left reference of the current root.

Similarly:

```java
root.right = insert(root.right, val);
```

Connects the returned node to the right reference.

**Important:** We must write `root = insert(root, val)` in the main method because the first insertion creates the root node.

## 9. BST Insertion Using Iteration

We can also insert nodes without recursion using a while loop.

```java
public static Node insertIterative(Node root, int val) {

    Node newNode = new Node(val);

    if (root == null) {
        return newNode;
    }

    Node curr = root;

    while (true) {

        if (val < curr.data) {

            if (curr.left == null) {
                curr.left = newNode;
                break;
            }

            curr = curr.left;
        }

        else if (val > curr.data) {

            if (curr.right == null) {
                curr.right = newNode;
                break;
            }

            curr = curr.right;
        }

        else {
            break;
        }
    }

    return root;
}
```

### Recursive vs Iterative Insertion

| Feature | Recursive | Iterative |
|---|---|---|
| Approach | Recursion | While loop |
| Data Structure | Call Stack | No recursion stack |
| Code | Shorter | Slightly longer |
| Space | O(H) | O(1) auxiliary space |

## 10. Time and Space Complexity

Let N = Number of nodes and H = Height of the BST.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insertion Time | O(log N) | O(N) |
| Recursive Space | O(log N) | O(N) |
| Iterative Auxiliary Space | O(1) | O(1) |

**Why can the worst case be O(N)?**

If values are inserted in sorted order, the BST can become skewed.

Example:

```text
10
  \
   20
     \
      30
        \
         40
           \
            50
```

In this situation, insertion may need to traverse all existing nodes.

## 11. Important BST Properties

1. Left subtree contains smaller values.
2. Right subtree contains greater values.
3. Inorder Traversal of a BST gives values in sorted ascending order.
4. Searching and insertion are efficient in a balanced BST.
5. A BST can become skewed if values are inserted in sorted order.
6. Duplicate handling depends on the implementation.

## 12. Important Interview Questions

**Q1. What is a Binary Search Tree?**

A BST is a Binary Tree in which the left subtree contains smaller values and the right subtree contains greater values than the root.

**Q2. What is the time complexity of BST insertion?**

Average case: O(log N).

Worst case: O(N).

**Q3. Why do we return root?**

To maintain the connection to the current subtree and return its root after insertion.

**Q4. Why do we use recursion?**

Because every left and right subtree is itself a Binary Search Tree.

**Q5. What happens if we insert duplicate values?**

In this implementation, duplicate values are ignored.

**Q6. What is a skewed BST?**

A BST in which nodes are connected mostly or entirely on one side, making it similar to a linked list.

**Q7. What is the difference between Binary Tree and BST?**

A Binary Tree has at most two children per node, whereas a BST additionally follows the ordering property.

## 13. Quick Revision

```java
public static Node insert(Node root, int val) {

    if (root == null) {
        return new Node(val);
    }

    if (val < root.data) {
        root.left = insert(root.left, val);
    }

    else if (val > root.data) {
        root.right = insert(root.right, val);
    }

    return root;
}
```

### Golden Rule

**BST → Smaller goes Left → Greater goes Right → Return Root**
