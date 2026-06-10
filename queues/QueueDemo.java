import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String args[]) {
		Queue<Integer> queue;
		queue = new LinkedList<Integer>();
		
		//Note that add places items at the end of the array output
		queue.add(11);
		queue.add(7);
		System.out.println(queue);
		System.out.println(queue.peek());
		
		//Remove not pop, note that you can use a print statement to display what is removed
		System.out.println(queue.remove());
		
		//Peek displays the element at front, the next one to be removed
		System.out.println(queue.peek());
		queue.remove();
		System.out.println(queue);
		
		//How do I empty the queue?
        queue.add(11);
		queue.add(7);
        queue.add(6);
        queue.add(4);
		while (!queue.isEmpty()) {
            queue.remove();
        }
        System.out.println(queue);

		//How do I access an element that is not in front?
        for (int i = 0; i < queue.size(); i++) {
            int curr = queue.remove();
            if (i == 2) {
                System.out.println("The third item is " + curr);
            }
            else {
                queue.add(curr);
            }
        }
        
	}
}