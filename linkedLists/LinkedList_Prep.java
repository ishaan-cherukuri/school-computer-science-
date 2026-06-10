
public class LinkedList_Prep {
	private class ListNode {
		public Object data;
		public ListNode next;
		
		private ListNode(Object da, ListNode ne){
			data = da;
			next = ne;
		}
		
		public Object getData() {
			return data;
		}
		public void setData(Object data) {
			this.data = data;
		}
		public ListNode getNext() {
			return next;
		}
		public void setNext(Object value) {
			ListNode a = new ListNode(value, null);
			this.next = a;
		}
		
	}


	private ListNode first; // points to the first element, null if empty
	private int size; // the number of elements in the list
	
	public LinkedList_Prep() {
		first = null;
	}


//method removeFirst will remove the First Node in the Linked List
public void removeFirst(){
	first = first.getNext();
}

//method addToEnd will install a new Node containing the parameter value
// at the end of the LinkedList
public void addToEnd(Object value) {
	ListNode curr = first;
    if (first == null) {
        first = new ListNode(value, null);
        return;
    }
	while (curr.getNext() != null) {
		curr = curr.getNext();
	}
	curr.setNext(value);

}
//method removeAllExceptLast will result in the LinkedList containing
//only one Node – the one originally at the end of the LinkedList
	public void removeAllExceptLast() {
		ListNode curr = first.getNext();
		ListNode prev = first;
		if (curr == null) {
			return;
		}
		while (curr.getNext() != null) {
			curr = curr.getNext();
			prev = prev.getNext();
		}
		prev.setNext(null);
		first = curr;
	}
	public String toString() {
		String res = "";
		ListNode curr = first;
		while (curr != null) {
			res += curr.getData();
            curr = curr.getNext();
		}
		return res;
	}
	public static void main(String[] args) {
        LinkedList_Prep list = new LinkedList_Prep();
        list.addToEnd(1);
        list.addToEnd(2);
        list.addToEnd(3);
        list.addToEnd(4);
        System.out.println(list.toString()); //Expected output: 1234
        // list.removeFirst();
        System.out.println(list.toString()); //Expected output: 234
        list.removeAllExceptLast();
        System.out.println(list.toString()); //Expected output: 4
    }
}
