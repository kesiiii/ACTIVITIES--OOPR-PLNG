import sys

print("----------Program 3: Analyze a User Entered Search Tree----------")

class Node:
    """One node of a binary tree."""

    def __init__(self, value):
        self.value = value
        self.left = None
        self.right = None


def preorder(root):
    """Root, Left, Right. An empty subtree returns []."""
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    """Left, Root, Right."""
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    """Left, Right, Root."""
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def insert(root, value):
    """Insert value into the BST and return the root. Duplicates are ignored."""
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    """Insert values in input order (never sorted). Empty list gives None."""
    root = None
    for value in values:
        root = insert(root, value)
    return root


def count_nodes(root):
    """Number of nodes in the tree."""
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    """Number of nodes that have no children."""
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    """Empty tree = 0, single node = 1."""
    if root is None:
        return 0
    return 1 + max(height(root.left), height(root.right))


def parse_values(line):
    """Return a list of ints from a line, or None if the line is invalid."""
    tokens = line.split()
    if len(tokens) > 100:
        print("Too many values. Enter at most 100 integers.")
        return None
    values = []
    for token in tokens:
        try:
            values.append(int(token))  # accepts negative integers
        except ValueError:
            print("Invalid token '" + token + "'. Enter the complete list again.")
            return None
    return values


def read_values():
    """Ask again until a valid list is entered. A blank line means an empty tree."""
    while True:
        line = input("Enter integers separated by spaces: ")
        values = parse_values(line)
        if values is not None:
            return values


def run_tests():
    sample = build_bst([40, 20, 60, 10, 30, 50, 70, 20])
    chain = build_bst([1, 2, 3])
    empty = build_bst(parse_values(""))
    tests = [
        ("Sample: unique nodes, leaves, height", (7, 4, 3),
         (count_nodes(sample), count_leaves(sample), height(sample))),
        ("Input 1 2 3: height and leaves", (3, 1), (height(chain), count_leaves(chain))),
        ("Blank input: empty traversals and zero statistics",
         ([], [], [], 0, 0, 0),
         (preorder(empty), inorder(empty), postorder(empty),
          count_nodes(empty), count_leaves(empty), height(empty))),
        ("Invalid text is rejected (retry)", None, parse_values("4 x 6")),
    ]
    passed = 0
    for label, expected, actual in tests:
        ok = expected == actual
        passed += ok
        print("[" + ("PASS" if ok else "FAIL") + "] " + label)
        print("       expected:", expected)
        print("       actual:  ", actual)
    print("Passed " + str(passed) + " of " + str(len(tests)) + " checks.")


def main():
    values = read_values()
    root = build_bst(values)
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))
    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes:", count_leaves(root))
    print("Height:", height(root))


if __name__ == "__main__":
    if len(sys.argv) > 1 and sys.argv[1] == "test":
        run_tests()
    else:
        main()