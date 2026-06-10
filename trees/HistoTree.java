public class HistoTree
{
    ThingNode root;

    public HistoTree()
    {
        root = null;
    }

    public void add(ThingCount tc)
    {
        if (root == null)
        {
            root = new ThingNode(new ThingCount(tc.getThing(), 1));
            return;
        }
        ThingNode current = root;
        while (true)
        {
            int cmp = tc.compareTo(current.value);
            if (cmp == 0)
            {
                current.value.setCount(current.value.getCount() + 1);
                return;
            }
            else if (cmp < 0)
            {
                if (current.left == null)
                {
                    current.left = new ThingNode(new ThingCount(tc.getThing(), 1));
                    return;
                }
                current = current.left;
            }
            else
            {
                if (current.right == null)
                {
                    current.right = new ThingNode(new ThingCount(tc.getThing(), 1));
                    return;
                }
                current = current.right;
            }
        }
    }

    public void remove(ThingCount tc)
    {
        ThingNode current = root;
        ThingNode parent = null;
        boolean isLeftChild = false;

        while (current != null && tc.compareTo(current.value) != 0)
        {
            parent = current;
            int cmp = tc.compareTo(current.value);
            if (cmp < 0)
            {
                current = current.left;
                isLeftChild = true;
            }
            else
            {
                current = current.right;
                isLeftChild = false;
            }
        }

        if (current == null) return;

        if (current.value.getCount() > 1)
        {
            current.value.setCount(current.value.getCount() - 1);
            return;
        }

        // count is 1, remove the node entirely
        if (current.left == null && current.right == null)
        {
            if (current == root) root = null;
            else if (isLeftChild) parent.left = null;
            else parent.right = null;
        }
        else if (current.left == null)
        {
            if (current == root) root = current.right;
            else if (isLeftChild) parent.left = current.right;
            else parent.right = current.right;
        }
        else if (current.right == null)
        {
            if (current == root) root = current.left;
            else if (isLeftChild) parent.left = current.left;
            else parent.right = current.left;
        }
        else
        {
            ThingCount smallest = removeSmallestRight(current);
            current.value = smallest;
        }
    }

    private ThingCount removeSmallestRight(ThingNode node)
    {
        ThingNode parent = node;
        ThingNode current = node.right;

        while (current.left != null)
        {
            parent = current;
            current = current.left;
        }

        ThingCount val = current.value;

        if (parent == node) parent.right = current.right;
        else parent.left = current.right;

        return val;
    }

    public void inOrder()
    {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(ThingNode node)
    {
        if (node == null) return;
        inOrder(node.left);
        System.out.println(node.value);
        inOrder(node.right);
    }

    public static void main(String[] args)
    {
        String[] words = {
            "the", "quick", "brown", "fox", "jumps", "over", "the", "lazy",
            "dog", "the", "fox", "ran", "over", "the", "hill", "the", "dog",
            "chased", "the", "fox", "quick", "brown", "dog", "jumps", "over"
        };

        HistoTree tree = new HistoTree();

        for (String word : words)
        {
            tree.add(new ThingCount(word, 1));
        }

        System.out.println("Word frequencies (in alphabetical order):");
        tree.inOrder();
    }
}
