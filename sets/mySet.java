import java.util.ArrayList;

public class mySet

{
	private ArrayList<Coin> items;

	public mySet()
	{
		items = new ArrayList<Coin>();
	}

	public mySet(mySet other)
	{
		items = new ArrayList<Coin>();
		addAll(other);
		
	}

	public boolean add(Coin obj)
	{

		items.add(obj);
		return true;
	}

	public void addAll(mySet c)
	{


		for(Coin item : c.items)
		{
			add(item);
		}
	}

	public void retainAll(mySet c)
	{
		if(c == null)
		{
			items.clear();
			return;
		}

		ArrayList<Coin> kept = new ArrayList<Coin>();

		for(Coin item : items)
		{
			if(c.items.contains(item))
			{
				kept.add(item);
			}
		}

		items = kept;
	}

	public void removeAll(mySet c)
	{


		for(int i = items.size() - 1; i >= 0; i--)
		{
			if(c.items.contains(items.get(i)))
			{
				items.remove(i);
			}
		}
	}

	public boolean contains(Coin obj)
	{
		return items.contains(obj);
	}

	public int size()
	{
		return items.size();
	}

	public boolean isEmpty()
	{
		return items.isEmpty();
	}

	public void clear()
	{
		items.clear();
	}

	public String toString()
	{
		String output = "";
		for (Coin coin : items)
		{
			output += coin + "\n";
		}
		return output;
	}
}
