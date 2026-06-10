import static java.lang.System.*;

public class Restaurant
{
	//this method will print the entire list on the screen
   public static void print(ListNode list)
   {
        ListNode curr = list;
        while (curr != null) {
            System.out.print(curr.getValue() + " ");
            curr = curr.getNext();
        }
        System.out.println();
   }		
	
	//this method will return the number of nodes present in list
	public static int nodeCount(ListNode list) {
   	int count = 0;
    ListNode curr = list;
    while (curr != null) {
        count ++;
        curr = curr.getNext();
    }
	return count;
	}
		
	//this method will create a new node with the same value as the first node and add this
	//new node to the list.  Once finished, the first node will occur twice.
	public static void doubleFirst(ListNode list) {
        ListNode a = new ListNode(list.getValue(), list.getNext());
        list.setNext(a);
	}

	//this method will create a new node with the same value as the last node and add this
	//new node at the end.  Once finished, the last node will occur twice.
	public static void doubleLast(ListNode list) {
        ListNode curr = list;
        while (curr.getNext() != null) {
            curr = curr.getNext();
        }
        ListNode a = new ListNode(curr.getValue(), null);
        curr.setNext(a);
	}
		
	//method skipEveryOther will remove every other node
	public static void skipEveryOther(ListNode list) {
        if ((list == null) || (list.getNext() == null)) {
            return;
        }
        ListNode curr = list;
        while (curr != null && curr.getNext() != null) {
            curr.setNext(curr.getNext().getNext());
            curr = curr.getNext();
        }
	}

	//this method will set the value of every xth node in the list
	public static void setXthNode(ListNode list, int x, Comparable value) {
		int count = 1;
        ListNode curr = list;
        while (curr != null) {
            if (count % x == 0) {
                curr.setValue(value);
            }
            count++;
            curr = curr.getNext();
        }
	}	

	//this method will remove every xth node in the list
	public static void removeXthNode(ListNode list, int x)
	{
		int count = 1;
        ListNode curr = list;
        while (curr != null) {
            count++;
            if (curr.getNext() != null && count % x == 0) {
                curr.setNext(curr.getNext().getNext());
            }
            curr = curr.getNext();
        }
	}		
}
