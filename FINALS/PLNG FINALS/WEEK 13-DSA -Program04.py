import sys

print("----------Program 4: Search and Traverse a Subtree----------")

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
    """Insert values in the given order (never sorted)."""
    root = None
    for value in values:
        root = insert(root, value)
    return root


def search(root, key):
    """Find the node holding key using the BST ordering rule, else None."""
    if root is None or root.value == key:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def sum_nodes(root):
    if root is None:
        return 0
    return root.value + sum_nodes(root.left) + sum_nodes(root.right)


def read_key():
    """Ask again until the search key is a valid integer."""
    while True:
        text = input("Search key: ").strip()
        try:
            return int(text)
        except ValueError:
            print("Invalid key. Enter an integer.")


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
    root = build_bst([50, 30, 70, 20, 40, 60, 80, 35, 45])
    n30 = search(root, 30)
    n35 = search(root, 35)
    tests = [
        ("Key 30: subtree inorder, count, sum", ([20, 30, 35, 40, 45], 5, 170),
         (inorder(n30), count_nodes(n30), sum_nodes(n30))),
        ("Key 35: one-node subtree", ([35], 1, 35),
         (preorder(n35), count_nodes(n35), sum_nodes(n35))),
        ("Key 99: Value not found", None, search(root, 99)),
        ("Original tree is unchanged after searching",
         [20, 30, 35, 40, 45, 50, 60, 70, 80], inorder(root)),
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

    print("Full tree")
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

    key = read_key()
    node = search(root, key)
    if node is None:
        print("Value not found")
        return
    print("Subtree rooted at", key)
    print("Preorder:", preorder(node))
    print("Inorder:", inorder(node))
    print("Postorder:", postorder(node))
    print("Subtree node count:", count_nodes(node))
    print("Subtree sum:", sum_nodes(node))

if __name__ == "__main__":
    if len(sys.argv) > 1 and sys.argv[1] == "test":
        run_tests()
    else:
        main()