import sys

print("----------Program 1: Traverse a Given Binary Tree----------")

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


NODE_LABELS = [
    "Root",
    "Left child of root",
    "Right child of root",
    "Left child of the left node",
    "Right child of the left node",
    "Left child of the right node",
    "Right child of the right node",
]


def build_tree(v):
    """Build the 7-node tree shape from seven values:
    v[0] root; v[1] left child; v[2] right child;
    v[3], v[4] children of v[1]; v[5], v[6] children of v[2]."""
    root = Node(v[0])
    root.left = Node(v[1])
    root.right = Node(v[2])
    root.left.left = Node(v[3])
    root.left.right = Node(v[4])
    root.right.left = Node(v[5])
    root.right.right = Node(v[6])
    return root


def read_node_values():
    """Ask for each of the seven node values; asks again if not an integer."""
    values = []
    for label in NODE_LABELS:
        while True:
            text = input(label + ": ").strip()
            try:
                values.append(int(text))
                break
            except ValueError:
                print("Invalid input. Enter an integer.")
    return values


def run_tests():
    root = build_tree([10, 5, 15, 2, 7, 12, 20])
    tests = [
        ("First preorder value is 10", 10, preorder(root)[0]),
        ("Last postorder value is 10", 10, postorder(root)[-1]),
        ("Each traversal has all 7 nodes exactly once",
         [True, True, True],
         [sorted(t(root)) == [2, 5, 7, 10, 12, 15, 20] for t in (preorder, inorder, postorder)]),
        ("Traversals of None return empty lists",
         [[], [], []], [preorder(None), inorder(None), postorder(None)]),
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
    print("Enter the value of each node in this tree shape:")
    print("        root")
    print("       /    \\")
    print("    left    right")
    print("    /  \\    /  \\")
    print("  LL   LR  RL   RR")
    root = build_tree(read_node_values())
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))


if __name__ == "__main__":
    if len(sys.argv) > 1 and sys.argv[1] == "test":
        run_tests()
    else:
        main()