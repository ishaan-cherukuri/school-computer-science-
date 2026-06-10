import java.util.LinkedList;

public class LLQueue implements MyQueue{
	LinkedList<Integer> myList= new LinkedList<Integer>();

	public boolean isEmpty(){
		return myList.isEmpty();
	}

	public boolean offer(Object x){
        Integer y = (Integer) x;
		return myList.offer(y);
	}

	public Integer poll(){
		return myList.poll();
	}

	public Integer peek(){
		return myList.peek();
	}

	public String toString(){
		return myList.toString();
	}
	/*
	Adds q to the end of the current queue. Make sure q is not cleared
	*/
	
	public void append(LLQueue q) {
		LinkedList<Integer> x = new LinkedList<Integer>(q.myList);
		while(!x.isEmpty()){
			myList.offer(x.poll());
		}
	}
	
	/* 
	 * Inserts q to the current queue alternately.
	*  Make sure q is not cleared
	*  Be sure to return a new copy of the resulting queue and avoid duplicate references
	*/
	public LLQueue alternate(LLQueue q)
	{
		LLQueue result = new LLQueue();
		LinkedList<Integer> x = new LinkedList<Integer>(myList);
		LinkedList<Integer> y = new LinkedList<Integer>(q.myList);
		while(!x.isEmpty() || !y.isEmpty()){
			if(!x.isEmpty()){
				result.offer(x.poll());
			}
			if(!y.isEmpty()){
				result.offer(y.poll());
			}
		}
		return result;
	}

	public static void main(String[] args) {
		LLQueue queue = new LLQueue();
		for (int k = 1; k <= 5; k++)
			queue.offer(k);
		
		LLQueue queue2 = new LLQueue();
		for (int k = 11; k <= 15; k++)
			queue2.offer(k);
		
		LLQueue queue3 = new LLQueue();
		for (int k = 21; k <= 27; k++)
			queue3.offer(k);
		
		queue.append(queue3);
		System.out.println(queue);
		while (!(queue.isEmpty())) {
			System.out.print(queue.poll() + " ");
		}
		
		LLQueue queue4 = queue3.alternate(queue2);
		System.out.println("Alternate");
		System.out.println(queue4);
		LLQueue queue5 = queue3.alternate(queue4);
		System.out.println("Alternate");
		System.out.println(queue5);
		}
}
	