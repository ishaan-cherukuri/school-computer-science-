public class BST {
    Node root;

    public BST() {
        root = null;
    }
    public void inOrder(Node curr) {
        if (curr == null) {
            return;
        }
        inOrder(root.left);
        System.out.println(curr.value);
        inOrder(root.right);
    }
    public void preOrder(Node curr) {
        if (curr == null) {
            return;
        }
        System.out.println(curr.value);
        preOrder(curr.left);
        preOrder(curr.right);
    }
    public void postOrder(Node curr) {
        if (curr == null) {
            return;
        }
        preOrder(curr.left);
        preOrder(curr.right);
        System.out.println(curr.value);
    }
    public int getSmallest(Node curr) {
        if (curr.left == null) {
            return curr.value; 
        }
        return getSmallest(curr.left);
    }
    public int getNumLeaves(Node curr) {
        if (curr == null) {
            return 0;
        }
        if (curr.left == null & curr.right == null) {
            return 1;
        }
        return getNumLeaves(curr.left) + getNumLeaves(curr.right);
    }
    public int getNumLevels(Node curr) {
        if (curr == null) {
            return 0;
        }
        if (curr.left == )
    }


}



public boolean isBalanced() {
    return checkHeight(getRoot()) != -1;
}


private int checkHeight(TreeNode node) {
    if (node == null) return 0;

    int leftHeight = checkHeight(node.getLeft());
    if (leftHeight == -1) return -1;   

    int rightHeight = checkHeight(node.getRight());
    if (rightHeight == -1) return -1;  

    int diff = Math.abs(leftHeight - rightHeight);
    if (diff > 1) return -1;          

    return Math.max(leftHeight, rightHeight) + 1;
}