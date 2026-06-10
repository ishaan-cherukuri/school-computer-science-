package stacks;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> s;
		s = new Stack<Integer>();
		s.push(88);
		s.push(23);
		s.push(11);
		System.out.println(s);

		//use pop to remove, remove also returns the value
        s.pop();
        System.out.println(s);
       
		//use peek to see what the current top element is
		s.peek();
        System.out.println(s);
		//How do I empty the stack?
		s.clear();
        System.out.println(s);
		//How do I access an element that is not on top?
		Stack<Integer> z;
        s.push(88);
		s.push(23);
		s.push(11);
		z = new Stack<Integer>();
        int x = 2;
        for (int i = 0; i < x; i++) {
            z.push(s.pop());
        }
        System.out.println(z.peek());

	}
	
}