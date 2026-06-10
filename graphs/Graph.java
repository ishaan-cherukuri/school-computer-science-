import java.util.Map;
import java.util.TreeMap;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class Graph
{
	private TreeMap<String, String> map;
	private boolean found;

	public Graph(String line)
	{
		map = new TreeMap<>();
		found = false;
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

	public void check(String one, String two, String beenThere)
	{
		if (map.containsKey(one))
		{
			String connections = map.get(one);
			if (connections.contains(two))
			{
				found = true;
			}
			else
			{
				for (int i = 0; i < connections.length(); i++)
				{
					String spot = String.valueOf(connections.charAt(i));
					if (!beenThere.contains(spot))
					{
						beenThere += spot;
						check(spot, two, beenThere);
					}
				}
			}
		}
	}

	public String toString()
	{
		return map.toString();
	}


	public static void main( String[] args ) throws IOException
	{
		Scanner file = new Scanner(new File("graph1.dat"));
		int howManyTimes = file.nextInt();
		file.nextLine();
		for(int x=0; x<howManyTimes; x++)
		{
			String connectionLine = file.nextLine();
			String query = file.nextLine().trim();
			Graph g = new Graph(connectionLine);
			String src = String.valueOf(query.charAt(0));
			String dst = String.valueOf(query.charAt(1));
			g.check(src, dst, src);
			out.println(src + " connects to " + dst + " == " + (g.found ? "yes" : "no"));
		}
	}



}