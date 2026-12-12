import sys

print("----------Program 2: Build and Traverse a Binary Search Tree----------")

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
    # equal value: repeated, ignore it
    return root


def build_bst(values):
    """Insert values in the given order (never sorted). Empty list gives None."""
    root = None
    for value in values:
        root = insert(root, value)
    return root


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
    root = build_bst([50, 30, 70, 20, 40, 60, 80, 30])
    tests = [
        ("Inorder is sorted", [20, 30, 40, 50, 60, 70, 80], inorder(root)),
        ("All traversals have 7 values (30 repeated)",
         [7, 7, 7], [len(preorder(root)), len(inorder(root)), len(postorder(root))]),
        ("Building from an empty list gives None", None, build_bst([])),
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
    print("Insertion list:", values)
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

if __name__ == "__main__":
    if len(sys.argv) > 1 and sys.argv[1] == "test":
        run_tests()
    else:
        main()