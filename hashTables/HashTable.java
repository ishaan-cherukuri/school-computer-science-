import java.util.LinkedList;
import java.util.Scanner;
import static java.lang.System.*;

public class HashTable
{
	private LinkedList[] table;

	public HashTable()
	{
		this(13);
	}

	public HashTable(int size)
	{
		table = new LinkedList[size];
		for (int i = 0; i < table.length; i++)
			table[i] = new LinkedList();
	}

	public void add(Object obj)
	{
		int bucket = Math.abs(obj.hashCode()) % table.length;
		if (!table[bucket].contains(obj))
			table[bucket].add(obj);
	}

	public String toString()
	{
		String output = "HASHTABLE\n";
		for (int i = 0; i < table.length; i++)
		{
			output += "bucket " + i;
			for (Object item : table[i])
				output += " " + item;
			output += "\n";
		}
		return output;
	}
}
