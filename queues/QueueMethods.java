import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Stack;

public class QueueMethods {

	// Returns a new queue that is the clone of one.
	public static Queue<String> clone(Queue<String> one) {
		return new LinkedList<String>(one);
	}

	
	public static Queue<String> reverse(Queue<String> one) {
		Queue<String> x = clone(one);
		Stack<String> temp = new Stack<String>();

		while (!x.isEmpty()) {
			temp.push(x.remove());
		}
		while (!temp.isEmpty()) {
			x.add(temp.pop());
		}
		return x;
	}

	public static Queue<String> alternate(Queue<String> x, Queue<String> y) {
		Queue<String> one = clone(x);
		Queue<String> two = clone(y);

		Queue<String> res = new LinkedList<String>();

		while (!one.isEmpty() || !two.isEmpty()) {
			if (!one.isEmpty()) {
				res.add(one.remove());
			}
			if (!two.isEmpty()) {
				res.add(two.remove());
			}
		}

		return res;
	}

	// add Queue y to the end of Queue x+
	public static Queue<String> append(Queue<String> x, Queue<String> two) {
		Queue<String> y = clone(two);

		while (!y.isEmpty()) {
			x.add(y.remove());
		}
		return x;
	}

	public static boolean isPalindrome(Queue<String> one) {
		Queue<String> x = clone(one);
		
		Queue<String> y = reverse(x);
		while (!x.isEmpty()) {
			if (!x.remove().equals(y.remove())) {
				return false;
			}
		}
		return true;
	}

	public static boolean isAlphabetical(Queue<String> one) {
		Queue<String> x = clone(one);
		if (x.isEmpty()) {
			return true;
		}

		String prev = x.remove();
		String curr;
		while (!x.isEmpty()) {
			curr = x.remove();
			if (prev.compareTo(curr) > 0) {
				return false;
			}
			prev = curr;
		}
		return true;
	}

	
	public static double getAverage(Queue<Integer> x) {
		Queue<Integer> one = new LinkedList<Integer>(x);
		if (one.isEmpty()) {
			return 0.0;
		}

		double size = 0;
		int total = 0;
		while (!one.isEmpty()) {
			total += one.remove();
			size++;
		}
		return total / size;
	}

	public static void main(String[] args) {
		Queue<String> x = new LinkedList<String>();
		x.add("a");
		x.add("b");
		x.add("c");
		x.add("d");
		System.out.println(x);
		System.out.println(reverse(x));

		Queue<String> y = new LinkedList<String>();
		y.add("e");
		y.add("f");
		y.add("g");
		y.add("h");

		System.out.println(alternate(x, y));
		System.out.println(append(x, y));
		System.out.println(isPalindrome(x));
		System.out.println(isAlphabetical(x));

		Queue<Integer> z = new LinkedList<Integer>();
		z.add(1);
		z.add(2);
		z.add(3);
		z.add(4);

		System.out.println(getAverage(z));


	}

}