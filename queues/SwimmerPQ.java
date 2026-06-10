import java.util.Arrays;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.PriorityQueue;

public class SwimmerPQ  
{
	private PriorityQueue<Swimmer> pQueue;

	public SwimmerPQ()
	{
		pQueue = new PriorityQueue<Swimmer>();
	}

	public void add(Swimmer obj)
	{
		pQueue.add(obj);
	}
	
	public Object getMin()
	{
		return pQueue.peek();
	}
	
	public Object removeMin()
	{
		return pQueue.poll();
	}
	
	public String getNaturalOrder()
	{
		PriorityQueue<Swimmer> temp = new PriorityQueue<Swimmer>(pQueue);
		String output = "";
		while(!temp.isEmpty())
		{
			output += temp.poll().toString() + "  ";
		}
		return output;		
	}

	public String toString()
	{
		PriorityQueue<Swimmer> temp = new PriorityQueue<Swimmer>(pQueue);
		String output = "";
		boolean first = true;
		while(!temp.isEmpty())
		{
			if(!first)
				output += " , ";
			output += temp.poll().toString();
			first = false;
		}
		return output;
	}
}
