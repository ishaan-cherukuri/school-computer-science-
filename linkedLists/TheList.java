

class TheList
{
   private ListNode front;
   
   public void add(int value)
   {
   	front = new ListNode(value, front);
   }

	/*
	 * remove will remove the 1st occurrence of value
	 * remove will not remove multiple occurrences of value
	 */
   public void remove(int value) 
   {
   	   		
		if (front == null) {
            return; 
        }

        if (front.getValue().equals(value)) {
            front = front.getNext();
            return;
        }

        ListNode current = front;
        while (current.getNext() != null) {
            if (current.getNext().getValue().equals(value)) {
                current.setNext(current.getNext().getNext());  
                return;
            }
            current = current.getNext();
        }
    }

    public boolean contains(int x)
    {

		//write the code to search for obj
	    ListNode current = front;
        while (current != null) {
            if (current.getValue().equals(x)) {
                return true;
            }
            current = current.getNext();
        }

   	return false;	
   }

   
   public String toString()
   {
   	String list = "";
   	return list;
   }
}