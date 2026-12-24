# Binary Tree Creation Using User Input (-1 for NULL) | Java

## 1. Introduction

In this method, we create a Binary Tree using user input and recursion.

Instead of manually creating nodes, we ask the user to enter data for each node.

**Important Rules:**
- If the user enters a number, create a new node.
- If the user enters `-1`, return `null`.
- First, create the left subtree.
- After completing the left subtree, create the right subtree.

We follow **Left to Right (Preorder) insertion**.

## 2. Node Class

First, create a Node class.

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

## 3. Java Code

```java
import java.util.Scanner;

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

        System.out.println("Enter data:");
        int val = sc.nextInt();

        // Base Case
        if (val == -1) {
            return null;
        }

        // Create New Node
        Node root = new Node(val);

        // Create Left Subtree
        System.out.println("Enter left child of " + val);
        root.left = createTree();

        // Create Right Subtree
        System.out.println("Enter right child of " + val);
        root.right = createTree();

        return root;
    }

    public static void main(String[] args) {

        Node root = createTree();

    }
}
```

## 4. Input Example

Let's take the following input:

```text
1 2 -1 -1 3 4 -1 -1 5 -1 -1
```

### Understanding Input

| Input | Meaning |
|---|---|
| 1 | Root Node |
| 2 | Left Child of 1 |
| -1 | Left Child of 2 is NULL |
| -1 | Right Child of 2 is NULL |
| 3 | Right Child of 1 |
| 4 | Left Child of 3 |
| -1 | Left Child of 4 is NULL |
| -1 | Right Child of 4 is NULL |
| 5 | Right Child of 3 |
| -1 | Left Child of 5 is NULL |
| -1 | Right Child of 5 is NULL |

## 5. Tree Diagram

The above input creates this Binary Tree:

```text
              1
             / \
            2   3
               / \
              4   5
```

## 6. Understanding Recursion Step by Step

### Step 1: Create Root Node

Input:
```text
1
```

```java
Node root = new Node(1);
```

Tree:
```text
    1
```

Now the program asks for the left child of 1.

### Step 2: Create Left Child

Input:
```text
2
```

```java
root.left = createTree();
```

Tree:
```text
    1
   /
  2
```

Now the program asks for the left child of 2.

### Step 3: Enter -1

Input:
```text
-1
```

```java
if (val == -1) {
    return null;
}
```

This means node 2 does not have a left child.

The recursive call returns `null`.

Now it asks for the right child of 2.

Again, input:
```text
-1
```

The right child of 2 is also `null`.

Now node 2 is completely created, so recursion returns node 2 to its parent (node 1).

### Step 4: Create Right Child of 1

Input:
```text
3
```

Now the program creates node 3 as the right child of node 1.

```text
      1
     / \
    2   3
```

### Step 5: Create Children of Node 3

Input:
```text
4 -1 -1 5 -1 -1
```

- Create node 4 as the left child of 3.
- `-1` means left child of 4 is NULL.
- `-1` means right child of 4 is NULL.
- Create node 5 as the right child of 3.
- `-1` means left child of 5 is NULL.
- `-1` means right child of 5 is NULL.

Final Tree:

```text
              1
             / \
            2   3
               / \
              4   5
```

## 7. How Recursion Works

The most important part of this code is:

```java
root.left = createTree();
root.right = createTree();
```

The execution follows this order:

1. Create the current node.
2. Recursively create its left subtree.
3. Recursively create its right subtree.
4. Return the current node to its parent.

**Remember:** The left subtree is completely created before the right subtree starts.

### Recursion Flow Diagram

```text
             createTree()
                  |
               Input 1
                  |
              Create 1
                  |
          Left: createTree()
                  |
               Input 2
                  |
              Create 2
                  |
          Left: createTree()
                  |
              Input -1
                  |
             Return null
                  |
         Right: createTree()
                  |
              Input -1
                  |
             Return null
                  |
           Return Node 2
                  |
          Right: createTree()
                  |
               Input 3
                  |
              Create 3
                  |
          Left: createTree()
                  |
               Input 4
                  |
              Create 4
                  |
           Both children NULL
                  |
           Return Node 4
                  |
         Right: createTree()
                  |
               Input 5
                  |
              Create 5
                  |
           Both children NULL
                  |
           Return Node 5
                  |
           Return Node 3
                  |
           Return Node 1
```

## 8. Why Do We Use -1?

A Binary Tree node can have:
- Both left and right children.
- Only a left child.
- Only a right child.
- No children.

We need a way to tell the program when a child does not exist.

Therefore, we use `-1` as a special value to represent NULL.

**Note:** This approach assumes `-1` is not a valid node value.

## 9. Time and Space Complexity

Let N be the number of actual nodes and H be the height of the tree.

| Complexity | Value | Reason |
|---|---|---|
| Time Complexity | O(N) | Every node and NULL position is processed once. |
| Space Complexity | O(H) | Recursive call stack depends on tree height. |

- Balanced Tree: O(log N) recursion stack.
- Skewed Tree: O(N) recursion stack.

## 10. Important Interview Points

**Q1. Why do we return null when the input is -1?**

Because -1 represents the absence of a node, so we return null.

**Q2. Why do we use recursion?**

Because every node can have two subtrees, and each subtree is itself a Binary Tree.

**Q3. Why do we call left before right?**

To construct the tree in preorder sequence: Root → Left → Right.

**Q4. What is the base case?**

```java
if (val == -1) {
    return null;
}
```

It stops further recursive calls for a missing node.

**Q5. What happens when we return root?**

It returns the completely constructed subtree to its parent node.

## 11. Quick Revision

```java
public static Node createTree() {

    int val = sc.nextInt();

    if (val == -1) {
        return null;
    }

    Node root = new Node(val);

    root.left = createTree();
    root.right = createTree();

    return root;
}
```

**Golden Rule:**

Root → Left → Right

`-1` → NULL

Every recursive call creates one subtree and returns its root to the parent.

---

**Next Method:** Binary Tree Creation Using Level Order Traversal (Queue).