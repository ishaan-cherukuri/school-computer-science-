public class TreeRunner {
    public static void main(String[] args) {
        BST tree = new BST();
        tree.add(90);
        tree.add(80);
        tree.add(100);
        tree.add(70);
        tree.add(85);
        tree.add(98);

        tree.inOrder();
        System.out.println();

        tree.preOrder();
        System.out.println();

        tree.postOrder();
        System.out.println();

        tree.revOrder();
        System.out.println();

        System.out.println("Vertical width is " + tree.getVWidth());
        System.out.println("Max width is " + tree.getMaxWidth());
        System.out.println("Number of levels is " + tree.getNumLevels());
        System.out.println("Smallest is " + tree.getSmallest());
        System.out.println("Largest is " + tree.getLargest());
        System.out.println("Number of leaves is " + tree.getNumLeaves());
        System.out.println("Number of nodes is " + tree.getNumNodes());
        System.out.println("The tree is " + (tree.isFullTree() ? "" : "not ") + "full.");
        System.out.println("The tree is " + (tree.isCompleteTree() ? "" : "not ") + "complete.");
    }
}
