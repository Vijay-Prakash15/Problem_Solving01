# Manual Node Creation in Binary Tree (Java)

## 1. What is Manual Node Creation?

Manual Node Creation means creating each node of a Binary Tree manually using the `new` keyword and connecting nodes using their `left` and `right` references.

In this method, we do not use user input or any insertion algorithm. We directly create nodes and connect them to form a tree.

## 2. Node Class

First, we create a `Node` class to represent each node of the Binary Tree.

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
| `int data` | Stores the value of the node. |
| `Node left` | Stores the reference of the left child. |
| `Node right` | Stores the reference of the right child. |
| `Node(int data)` | Constructor used to create a new node. |

**Important:**
- Every new node initially has `left = null`.
- Every new node initially has `right = null`.
- `null` means there is no child connected to that side.

## 3. Manual Node Creation

```java
class Main {
    public static void main(String[] args) {

        // Creating Root Node
        Node root = new Node(10);

        // Creating Left and Right Child
        root.left = new Node(3);
        root.right = new Node(4);

        // Creating Children of Node 4
        root.right.left = new Node(23);
        root.right.right = new Node(12);

        // Creating Left Child of Node 23
        root.right.left.left = new Node(26);
    }
}
```

## 4. Tree Diagram

The above code creates the following Binary Tree:

```text
             10
            /  \
           3    4
               / \
              23  12
             /
            26
```

## 5. Understanding Node Connections

Let's understand how each statement connects nodes.

### Step 1: Create Root Node

```java
Node root = new Node(10);
```

```text
       10
      /  \
   null  null
```

Here, `root` points to the node containing `10`.

### Step 2: Create Left Child

```java
root.left = new Node(3);
```

```text
       10
      /
     3
```

The left reference of node `10` now points to node `3`.

### Step 3: Create Right Child

```java
root.right = new Node(4);
```

```text
       10
      /  \
     3    4
```

The right reference of node `10` now points to node `4`.

### Step 4: Create Children of Node 4

```java
root.right.left = new Node(23);
root.right.right = new Node(12);
```

```text
       10
      /  \
     3    4
         / \
        23  12
```

Here:
- `root.right` refers to node `4`.
- `root.right.left` refers to the left child of node `4`.
- `root.right.right` refers to the right child of node `4`.

### Step 5: Create Child of Node 23

```java
root.right.left.left = new Node(26);
```

```text
       10
      /  \
     3    4
         / \
        23  12
       /
      26
```

Here, `root.right.left` refers to node `23`, so its left child becomes `26`.

## 6. Important Points to Remember

1. `root` represents the starting node of the Binary Tree.
2. Every node contains three parts:
   - Data
   - Left reference
   - Right reference
3. Use the `new` keyword to create a node.
4. Use `.left` to connect a left child.
5. Use `.right` to connect a right child.
6. A node can have:
   - No children (Leaf Node).
   - Only a left child.
   - Only a right child.
   - Both left and right children.

## 7. Time and Space Complexity

For creating `N` nodes:

| Complexity | Value | Reason |
|---|---|---|
| Time Complexity | O(N) | Each node is created once. |
| Space Complexity | O(N) | Memory is required to store N nodes. |

## 8. Quick Revision

```java
Node root = new Node(10);  // Root

root.left = new Node(3);   // Left Child
root.right = new Node(4);  // Right Child

root.left.left = new Node(5);
root.left.right = new Node(6);

root.right.left = new Node(7);
root.right.right = new Node(8);
```

### Resulting Tree

```text
           10
          /  \
         3    4
        / \  / \
       5  6 7   8
```

**Remember:** Manual Node Creation is the simplest way to understand how nodes are connected in a Binary Tree before learning insertion using user input, recursion, or other approaches.