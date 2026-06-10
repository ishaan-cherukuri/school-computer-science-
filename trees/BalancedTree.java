public class BalancedTree<T extends Comparable<T>> {
    private TreeNode<T> root;

    public BalancedTree() {
        root = null;
    }

    public TreeNode<T> getRoot() {
        return root;
    }

    public void add(T val) {
        root = add(val, root);
    }

    private int height(TreeNode<T> node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }

    private int getBalance(TreeNode<T> node) {
        if (node == null) return 0;
        return height(node.getLeft()) - height(node.getRight());
    }

    private TreeNode<T> rotateRight(TreeNode<T> y) {
        TreeNode<T> x = y.getLeft();
        TreeNode<T> temp = x.getRight();
        x.setRight(y);
        y.setLeft(temp);
        return x;
    }

    private TreeNode<T> rotateLeft(TreeNode<T> x) {
        TreeNode<T> y = x.getRight();
        TreeNode<T> temp = y.getLeft();
        y.setLeft(x);
        x.setRight(temp);
        return y;
    }

    private TreeNode<T> add(T val, TreeNode<T> node) {
        if (node == null) return new TreeNode<T>(val, null, null);

        if (val.compareTo(node.getValue()) < 0)
            node.setLeft(add(val, node.getLeft()));
        else if (val.compareTo(node.getValue()) > 0)
            node.setRight(add(val, node.getRight()));
        else
            return node;

        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && val.compareTo(node.getLeft().getValue()) < 0)
            return rotateRight(node);

        // Right Right
        if (balance < -1 && val.compareTo(node.getRight().getValue()) > 0)
            return rotateLeft(node);

        // Left Right
        if (balance > 1 && val.compareTo(node.getLeft().getValue()) > 0) {
            node.setLeft(rotateLeft(node.getLeft()));
            return rotateRight(node);
        }

        // Right Left
        if (balance < -1 && val.compareTo(node.getRight().getValue()) < 0) {
            node.setRight(rotateRight(node.getRight()));
            return rotateLeft(node);
        }

        return node;
    }

    public boolean isBalanced() {
        return checkHeight(root) != -1;
    }

    private int checkHeight(TreeNode<T> node) {
        if (node == null) return 0;

        int leftHeight = checkHeight(node.getLeft());
        if (leftHeight == -1) return -1;

        int rightHeight = checkHeight(node.getRight());
        if (rightHeight == -1) return -1;

        if (Math.abs(leftHeight - rightHeight) > 1) return -1;

        return Math.max(leftHeight, rightHeight) + 1;
    }
}
