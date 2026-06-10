package stacks;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListStack {
    private ArrayList<Object> res;
    public ArrayListStack() {
        res = new ArrayList<Object>();
    }

    public Object push(Object item) {
        res.add(item);
        return item;
    }
	public Object pop() {
        if (res.isEmpty()) {
            return "Empty Stack";
        }
        Object last = res.get(res.size() - 1);
        res.remove(res.size() - 1);
        return last;

    }

	public Object peek() {
        if (res.isEmpty()) {
            return "Empty Stack";
        }
        return res.getLast();
    }

	public boolean isEmpty() {
        return res.isEmpty();
    }
	public int size() {
        return res.size();
    }

	public int search (Object a) {
        int real = 1;
        for (int i = res.size() - 1; i >= 0; i--) {
            if (res.get(i).equals(a)) {
                return real;
            }
            real++;
        }
        return -1;
    }

	public String toString() {
        return res.toString();
    }
}
