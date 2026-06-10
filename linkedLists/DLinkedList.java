import java.util.NoSuchElementException;


public class DLinkedList<E>  implements DoubleList<E>{
	private DListNode firstNode;
	private DListNode lastNode;

	/**
	 * Construct an empty list
	 */
	public DLinkedList() {
		firstNode = null;
		lastNode = null;
	}

	public void addLast(Object o) {
		lastNode.setNext(new DListNode(o, null, lastNode));
		lastNode = lastNode.getNext();
	}
	public void exceptLast() {
		DListNode prev;
	}
	public void addFirst(Object o) {
		firstNode = new DListNode(o, firstNode, null);
		if (lastNode == null) {
			lastNode = firstNode;
		}
	}

	public void clear() {
		firstNode = null;
		lastNode = null;
	}
	public Object getFirst() {
		return firstNode.getValue();
	}
	public Object getLast() {
		return lastNode.getValue();
	}

	public Object removeFirst() {
		Object val = firstNode.getValue();
		firstNode.getNext().setPrevious(null);
		firstNode = firstNode.getNext();
		return val;
	}
	public Object removeLast() {
		Object val = lastNode.getValue();
		lastNode.getPrevious().setNext(null);
		lastNode = lastNode.getPrevious();
		return val;
	}
	public String toString() {
		String result = "";
		DListNode current = firstNode;
		while (current != null) {
			result += current.toString() + " ";
			current = current.getNext();
		}
		return result;
	}
	public int size() {
		int count = 0;
		DListNode current = firstNode;
		while (current != null) {
			count++;
			current = current.getNext();
		}
		return count;
	}
	public boolean isEmpty() {
		return firstNode == null;
	}
	public boolean remove(Object o) {
		DListNode current = firstNode;
		while (current != null) {
			if (current.getValue().equals(o)) {
				if (current.getPrevious() != null) {
					current.getPrevious().setNext(current.getNext());
				} 
				else {
					firstNode = current.getNext();
				}
				if (current.getNext() != null) {
					current.getNext().setPrevious(current.getPrevious());
				} 
				else {
					lastNode = current.getPrevious();
				}
				if (firstNode != null) {
					firstNode.setPrevious(null);
				}
				return true;
			}
			current = current.getNext();
		}
		return false;
		}
	public static void main(String[] args) {
		DLinkedList<Integer> list = new DLinkedList<>();
		System.out.println(list.isEmpty());
		list.addFirst(10);
		list.addFirst(20);
		list.addFirst(30);
		System.out.println(list.toString());
		System.out.println(list.size());
		System.out.println(list.getFirst());
		System.out.println(list.getLast());

		list.addLast(5);
		list.addLast(0);
		System.out.println(list.toString());
		System.out.println(list.size());

		System.out.println(list.removeFirst());
		System.out.println(list.toString());

		System.out.println(list.removeLast());
		System.out.println(list.toString());

		System.out.println(list.remove(10));
		System.out.println(list.toString());
		System.out.println(list.remove(99));
		System.out.println(list.size());
		list.clear();
		System.out.println(list.toString());
		System.out.println(list.isEmpty());

	}
}