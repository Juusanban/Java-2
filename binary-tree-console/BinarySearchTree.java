
public class BinarySearchTree {
    private TreeNode root;

    public BinarySearchTree() {
        root = null;
    }

    public void insert(int value) {
        root = insertNode(root, value);
    }

    private TreeNode insertNode(TreeNode node, int value) {
        if (node == null) {
            return new TreeNode(value);
        }

        if (value < node.value) {
            node.left = insertNode(node.left, value);
        } else if (value > node.value) {
            node.right = insertNode(node.right, value);
        }

        return node;
    }

    public boolean search(int value) {
        return searchNode(root, value);
    }

    private boolean searchNode(TreeNode node, int value) {
        if (node == null) {
            return false;
        }

        if (value == node.value) {
            return true;
        }

        if (value < node.value) {
            return searchNode(node.left, value);
        } else {
            return searchNode(node.right, value);
        }
    }

    public void printInOrder() {
        printInOrderNode(root);
        System.out.println();
    }

    private void printInOrderNode(TreeNode node) {
        if (node == null) {
            return;
        }

        printInOrderNode(node.left);
        System.out.print(node.value + " ");
        printInOrderNode(node.right);
    }

    public void printPreOrder() {
        printPreOrderNode(root);
        System.out.println();
    }

    private void printPreOrderNode(TreeNode node) {
        if (node == null) {
            return;
        }

        System.out.print(node.value + " ");
        printPreOrderNode(node.left);
        printPreOrderNode(node.right);
    }

    public void printPostOrder() {
        printPostOrderNode(root);
        System.out.println();
    }

    private void printPostOrderNode(TreeNode node) {
        if (node == null) {
            return;
        }

        printPostOrderNode(node.left);
        printPostOrderNode(node.right);
        System.out.print(node.value + " ");
    }

}