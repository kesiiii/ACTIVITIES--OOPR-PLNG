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
    """Insert value into a BST and return the root. Duplicates are ignored."""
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


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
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


def sum_nodes(root):
    if root is None:
        return 0
    return root.value + sum_nodes(root.left) + sum_nodes(root.right)


def search(root, key):
    """Find the node holding key using the BST ordering rule, else None."""
    if root is None or root.value == key:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def mirror_copy(root):
    """Return a NEW tree with left and right swapped at every node.
    The original tree is not changed."""
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node


def print_traversals(root):
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))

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


def read_integer(prompt):
    """Ask again until the input is a valid integer."""
    while True:
        text = input(prompt).strip()
        try:
            return int(text)
        except ValueError:
            print("Invalid input. Enter an integer.")


# ---------------------------------------------------------------------------
# Program 1: Traverse a Given Binary Tree
# ---------------------------------------------------------------------------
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


def program1():
    print("Enter the value of each node in this tree shape:")
    print("        root")
    print("       /    \\")
    print("    left    right")
    print("    /  \\    /  \\")
    print("  LL   LR  RL   RR")
    values = [read_integer(label + ": ") for label in NODE_LABELS]
    root = build_tree(values)
    print_traversals(root)


# ---------------------------------------------------------------------------
# Program 2: Build and Traverse a Binary Search Tree
# ---------------------------------------------------------------------------
def program2():
    values = read_values()
    root = build_bst(values)
    print("Insertion list:", values)
    print_traversals(root)


# ---------------------------------------------------------------------------
# Program 3: Analyze a User Entered Search Tree
# ---------------------------------------------------------------------------
def program3():
    values = read_values()
    root = build_bst(values)
    print_traversals(root)
    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes:", count_leaves(root))
    print("Height:", height(root))


# ---------------------------------------------------------------------------
# Program 4: Search and Traverse a Subtree
# ---------------------------------------------------------------------------
def program4():
    values = read_values()
    root = build_bst(values)
    print("Full tree")
    print_traversals(root)

    key = read_integer("Search key: ")
    node = search(root, key)
    if node is None:
        print("Value not found")
        return
    print("Subtree rooted at", key)
    print_traversals(node)
    print("Subtree node count:", count_nodes(node))
    print("Subtree sum:", sum_nodes(node))


# ---------------------------------------------------------------------------
# Program 5: Mirror a Tree and Compare Traversals
# ---------------------------------------------------------------------------
def program5():
    values = read_values()
    root = build_bst(values)

    original_pre = preorder(root)
    original_in = inorder(root)
    original_post = postorder(root)

    print("Original tree")
    print_traversals(root)

    mirrored = mirror_copy(root)
    print("Mirrored tree")
    print_traversals(mirrored)

    print("Inorder reversed:", inorder(mirrored) == list(reversed(original_in)))
    unchanged = (preorder(root) == original_pre
                 and inorder(root) == original_in
                 and postorder(root) == original_post)
    print("Original unchanged:", unchanged)
    print("A mirror generally reverses the usual BST ordering.")


# ---------------------------------------------------------------------------
# Menu
# ---------------------------------------------------------------------------
PROGRAMS = {
    "1": ("Program 1: Traverse a Given Binary Tree", program1),
    "2": ("Program 2: Build and Traverse a Binary Search Tree", program2),
    "3": ("Program 3: Analyze a User Entered Search Tree", program3),
    "4": ("Program 4: Search and Traverse a Subtree", program4),
    "5": ("Program 5: Mirror a Tree and Compare Traversals", program5),
}


def main():
    while True:
        print()
        print("===== PYTHON TREE TRAVERSAL PROGRAMS =====")
        for key in PROGRAMS:
            print(key + "  " + PROGRAMS[key][0])
        print("0  Exit")
        choice = input("Choose a program: ").strip()
        if choice == "0":
            print("Goodbye!")
            return
        if choice not in PROGRAMS:
            print("Invalid choice. Enter a number from 0 to 5.")
            continue
        print()
        print(PROGRAMS[choice][0])
        print("-" * len(PROGRAMS[choice][0]))
        PROGRAMS[choice][1]()


if __name__ == "__main__":
    main()