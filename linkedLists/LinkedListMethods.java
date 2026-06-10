import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListMethods {
//1. return a newLL a at the end of b
public static LinkedList<String> append(LinkedList<String> a, LinkedList<String> b){
	LinkedList<String> res = new LinkedList<String>();
	res.addAll(a);
	res.addAll(b);
	return res;
}

//2. return a newLL of alternating values
public static LinkedList<String>alternateMerge(LinkedList<String> a, LinkedList<String> b){
	LinkedList<String> res = new LinkedList<>();
    
    Iterator<String> itA = a.iterator();
    Iterator<String> itB = b.iterator();
    
    while (itA.hasNext() || itB.hasNext()) {
        if (itA.hasNext()) {
            res.add(itA.next()); 
        }
        if (itB.hasNext()) {
            res.add(itB.next());
        }
    }
    
    return res;
}

//3. return a newLL of reverse values
public static LinkedList<String> reverse (LinkedList<String> staff){
	LinkedList<String> res = new LinkedList<String>();
	Iterator<String> itA = staff.iterator();

	while (itA.hasNext()) {
		res.addFirst(itA.next());
	}
	return res;
}

//4. return a newLL with a duplicate of each item (HTJW will become HHTTJJWW)
public static LinkedList<String> duplicate (LinkedList<String> staff){
	LinkedList<String> res = new LinkedList<String>();
	for (String s : staff) {
		res.add(s);
		res.add(s);
	}
	return res;
}

//5. return a newLL with a repeat of the list at the end (HTJW will become HTJWHTJW)
public static LinkedList<String> repeat (LinkedList<String> staff){
	LinkedList<String> res = new LinkedList<String>();
	res.addAll(staff);
	res.addAll(staff);
	return res;
}

//6. Write a method that will search for and delete an inputted string
public static void delete (LinkedList<String> staff, String searchFor){
	Iterator<String> it = staff.iterator();
	while (it.hasNext()) {
		if (it.next().equals(searchFor)) {
			it.remove();
			return;
		}
	}
}
//7. Write a method that will merge 2 LinkedLists in alphabetical order 
// precondition: both LinkedLists are in order
public static LinkedList<String> merge(LinkedList<String> one, LinkedList<String> two) {
    LinkedList<String> res = new LinkedList<>();

    Iterator<String> itA = one.iterator();
    Iterator<String> itB = two.iterator();

    String nextA = itA.hasNext() ? itA.next() : null;
    String nextB = itB.hasNext() ? itB.next() : null;

    while (nextA != null || nextB != null) {
        if (nextA != null && nextB != null) {
            if (nextA.compareTo(nextB) <= 0) {
                res.add(nextA);
                nextA = itA.hasNext() ? itA.next() : null;
            } else {
                res.add(nextB);
                nextB = itB.hasNext() ? itB.next() : null;
            }
        } else if (nextA != null) {
            res.add(nextA);
            nextA = itA.hasNext() ? itA.next() : null;
        } else {
            res.add(nextB);
            nextB = itB.hasNext() ? itB.next() : null;
        }
    }

    return res;
}
public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<>();
        a.add("A");
        a.add("B");
        LinkedList<String> b = new LinkedList<>();
        b.add("C");
        b.add("D");
        System.out.println("Append: " + LinkedListMethods.append(a, b)); // [A, B, C, D]

        LinkedList<String> c = new LinkedList<>();
        c.add("A");
        c.add("C");
        LinkedList<String> d = new LinkedList<>();
        d.add("B");
        d.add("D");
        d.add("E");
        System.out.println("Alternate Merge: " + LinkedListMethods.alternateMerge(c, d)); // [A, B, C, D, E]

        LinkedList<String> e = new LinkedList<>();
        e.add("H");
        e.add("T");
        e.add("J");
        e.add("W");
        System.out.println("Reverse: " + LinkedListMethods.reverse(e)); // [W, J, T, H]

        LinkedList<String> f = new LinkedList<>();
        f.add("H");
        f.add("T");
        f.add("J");
        f.add("W");
        System.out.println("Duplicate: " + LinkedListMethods.duplicate(f)); // [H, H, T, T, J, J, W, W]

        LinkedList<String> g = new LinkedList<>();
        g.add("H");
        g.add("T");
        g.add("J");
        g.add("W");
        System.out.println("Repeat: " + LinkedListMethods.repeat(g)); // [H, T, J, W, H, T, J, W]

        LinkedList<String> h = new LinkedList<>();
        h.add("A");
        h.add("B");
        h.add("C");
        LinkedListMethods.delete(h, "C");
        System.out.println("After delete: " + h); // [A, B]

        LinkedList<String> i = new LinkedList<>();
        i.add("A");
        i.add("B");
        i.add("C");

        LinkedList<String> j = new LinkedList<>();
        j.add("X");
        j.add("Y");
        j.add("Z");
        System.out.println("Merge sorted lists: " + LinkedListMethods.merge(i, j)); // [A, B, C, D]
    }
}