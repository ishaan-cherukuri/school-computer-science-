import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Scanner;
import static java.lang.System.*;

import java.io.File;
import java.io.FileNotFoundException;

public class Relatives
{
	private Map<String,Set<String>> map;

	public Relatives()
	{
		map = new TreeMap<String,Set<String>>();

		try
		{
			Scanner file = new Scanner(new File("relatives.txt"));
			int size = file.nextInt();
			file.nextLine();

			for(int i = 0; i < size; i++)
			{
				String entry = file.nextLine();
				setPersonRelative(entry);
			}

			file.close();
		}
		catch(FileNotFoundException e)
		{
			out.println("file not found");
		}


	}

	public void setPersonRelative(String line)
	{
		String[] personRelative = line.split(" ");
		String one = personRelative[0];
		String two = personRelative[1];
		if (map.containsKey(one)) {
			map.get(one).add(two);
		}
		else {
			Set<String> x = new TreeSet<String>();
			x.add(two);
			map.put(one, x);
		}
	}


	public void bothWays()
	{
		Map<String,Set<String>> copy = new TreeMap<String,Set<String>>();
		for (String person : map.keySet()) {
			for (String relative : map.get(person)) {
				if (!copy.containsKey(person)) {
					copy.put(person, new TreeSet<String>());
				}
				copy.get(person).add(relative);

				if (!copy.containsKey(relative)) {
					copy.put(relative, new TreeSet<String>());
				}
				copy.get(relative).add(person);
			}
		}
		map = copy;
	}

	public String getRelatives(String person) {
		String x = "";
		x += person + " is related to ";
		for (String token: map.get(person)) {
			x += token + " ";
		}
		return x;
	}
	


	public String toString()
	{
		String output = "";
		for (String person : map.keySet()) {
			output += person + " is related to ";
			for (String relative : map.get(person)) {
				output += relative + " ";
			}
			output = output.trim() + "\n";
		}
		return output;
	}
}
