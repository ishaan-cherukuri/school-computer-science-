import java.util.ArrayList;

public class Tree {
	private static TreeNode root;
	
	public Tree(TreeNode r) {
		root = r;
	}
	
	public static TreeNode getRoot() {
		return root;
	}
	
	public TreeNode add(Comparable val) {
		return add(val, root);
	}
	//give code prior to this
	
	//What are some of the cases I need to consider?
	private TreeNode add(Comparable val, TreeNode tree)
	{
	   
	}
    public boolean find(Comparable val, TreeNode tree) {
        if (tree == null) {
            tree.get
        }
    }
	
	public static void main(String args[]) {
		Tree oak=new Tree(new TreeNode(10, null, null));
		
		oak.add(20);
		oak.add(5);
		
		System.out.println(oak.getRoot());
		System.out.println(oak.getRoot().getLeft());
		System.out.println(oak.getRoot().getRight());
		//what happens to the above print statements if I change the root?
	}
	
}