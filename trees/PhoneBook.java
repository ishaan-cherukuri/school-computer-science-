import java.io.File;
import java.util.Scanner;

public class PhoneBook {
    private BalancedTree<PhoneEntry> book;

    public PhoneBook() {
        book = new BalancedTree<PhoneEntry>();
        load();
    }

    public void add(PhoneEntry a) {
        book.add(a);
    }

    public void load() {
        File one = new File("phoneBST.txt");
        String name, number;
        try {
            Scanner in = new Scanner(one);
            while (in.hasNext()) {
                name = in.next();
                number = in.next();
                add(new PhoneEntry(name, number));
            }
        } catch (Exception e) {
            System.out.println("File not found");
        }
    }

    public void display() {
        display(book.getRoot());
    }

    private void display(TreeNode<PhoneEntry> node) {
        if (node == null) return;
        display(node.getLeft());
        System.out.println(node.getValue());
        display(node.getRight());
    }

    // Returns phone number for the given name
    public String lookUp(String lookFor) {
        return lookUp(book.getRoot(), lookFor);
    }

    private String lookUp(TreeNode<PhoneEntry> node, String lookFor) {
        if (node == null) return "Not found";
        int cmp = lookFor.compareTo(node.getValue().getName());
        if (cmp == 0)
            return node.getValue().getNumber();
        else if (cmp < 0)
            return lookUp(node.getLeft(), lookFor);
        else
            return lookUp(node.getRight(), lookFor);
    }

    // Returns the name given a phone number
    public String reverseLookUp(String lookFor) {
        return reverseLookUp(book.getRoot(), lookFor);
    }

    private String reverseLookUp(TreeNode<PhoneEntry> node, String lookFor) {
        if (node == null) return "Not found";
        if (node.getValue().getNumber().equals(lookFor))
            return node.getValue().getName();
        String left = reverseLookUp(node.getLeft(), lookFor);
        if (!left.equals("Not found")) return left;
        return reverseLookUp(node.getRight(), lookFor);
    }

    public static void main(String[] args) {
        PhoneBook yellow = new PhoneBook();
        yellow.display();
        System.out.println(yellow.lookUp("Connolly"));
        System.out.println(yellow.lookUp("Alvarez"));
        System.out.println(yellow.reverseLookUp("9810521"));
        System.out.println(yellow.reverseLookUp("98404"));
    }
}
