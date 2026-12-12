import sys

print("----------Program 5: Mirror a Tree and Compare Traversals----------")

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


def mirror_copy(root):
    """Return a NEW tree with left and right swapped at every node.
    The original tree is not changed."""
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node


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
    root = build_bst([40, 20, 60, 10, 30, 50, 70, 20])
    mirrored = mirror_copy(root)
    tests = [
        ("Original inorder", [10, 20, 30, 40, 50, 60, 70], inorder(root)),
        ("Mirror inorder is the original reversed",
         [70, 60, 50, 40, 30, 20, 10], inorder(mirrored)),
        ("Empty tree mirrors to None; single node keeps its value",
         (None, [5]), (mirror_copy(None), preorder(mirror_copy(Node(5))))),
        ("Mirrored root is a different object", True, mirrored is not root),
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

    original_pre = preorder(root)
    original_in = inorder(root)
    original_post = postorder(root)

    print("Original tree")
    print("Preorder:", original_pre)
    print("Inorder:", original_in)
    print("Postorder:", original_post)

    mirrored = mirror_copy(root)
    print("Mirrored tree")
    print("Preorder:", preorder(mirrored))
    print("Inorder:", inorder(mirrored))
    print("Postorder:", postorder(mirrored))

    print("Inorder reversed:", inorder(mirrored) == list(reversed(original_in)))
    unchanged = (preorder(root) == original_pre
                 and inorder(root) == original_in
                 and postorder(root) == original_post)
    print("Original unchanged:", unchanged)
    print("A mirror generally reverses the usual BST ordering.")


if __name__ == "__main__":
    if len(sys.argv) > 1 and sys.argv[1] == "test":
        run_tests()
    else:
        main()