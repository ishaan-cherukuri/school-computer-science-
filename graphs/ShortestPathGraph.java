import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import static java.lang.System.*;

public class ShortestPathGraph
{
	private TreeMap<String, String> map;
	boolean yayOrNay;
	int shortest;

	public ShortestPathGraph(String line)
	{
		map = new TreeMap<>();
		yayOrNay = false;
		shortest = Integer.MAX_VALUE;
		String[] edges = line.trim().split(" ");
		for (String edge : edges)
		{
			String a = String.valueOf(edge.charAt(0));
			String b = String.valueOf(edge.charAt(1));
			map.put(a, map.getOrDefault(a, "") + b);
			map.put(b, map.getOrDefault(b, "") + a);
		}
	}

	public boolean contains(String letter)
	{
		return map.containsKey(letter);
	}

	public void check(String first, String second, String placesUsed, int steps)
	{
		if (map.containsKey(first))
		{
			String connections = map.get(first);
			if (connections.contains(second))
			{
				yayOrNay = true;
				if (steps + 1 < shortest)
					shortest = steps + 1;
			}
			else
			{
				for (int i = 0; i < connections.length(); i++)
				{
					String spot = String.valueOf(connections.charAt(i));
					if (!placesUsed.contains(spot))
						check(spot, second, placesUsed + spot, steps + 1);
				}
			}
		}
	}

	public String toString()
	{
		return map.toString();
	}
}