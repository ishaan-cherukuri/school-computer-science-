public class TreeNode<T> {
    private T value;
    private TreeNode<T> left, right;

    public TreeNode(T val, TreeNode<T> l, TreeNode<T> r) {
        value = val;
        left = l;
        right = r;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T val) {
        value = val;
    }

    public TreeNode<T> getLeft() {
        return left;
    }

    public TreeNode<T> getRight() {
        return right;
    }

    public void setLeft(TreeNode<T> l) {
        left = l;
    }

    public void setRight(TreeNode<T> r) {
        right = r;
    }

    @Override
    public String toString() {
        return value.toString();
    }
}