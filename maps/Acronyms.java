import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import static java.lang.System.*;

public class Acronyms
{
	private Map<String,String> pairs;


	public Acronyms(String fileName)
	{
		pairs = new TreeMap<String,String>();

		try
		{
			Scanner file = new Scanner(new File(fileName));
			int size = file.nextInt();
			file.nextLine();

			for(int i = 0; i < size; i++)
			{
				String entry = file.nextLine();
				putEntry(entry);
			}

			file.close();
		}
		catch(FileNotFoundException e)
		{
			out.println("file not found: " + fileName);
		}
	}

	public void putEntry(String entry)
	{
		String[] list = entry.split("\\s+-\\s+", 2);
		if(list.length == 2)
		{
			String acronym = list[0];
			String phrase = list[1];
			pairs.put(acronym, phrase);
		}
	}

	public String convert(String sent)
	{
		String expanded = pairs.get(sent);
		if(expanded == null)
		{
			return sent;
		}
		return expanded;
	}

	public String convertLine(String line)
	{
		String[] words = line.split("\\s+");
		StringBuilder output = new StringBuilder();

		for(int i = 0; i < words.length; i++)
		{
			output.append(convert(words[i]));
			if(i < words.length - 1)
			{
				output.append(" ");
			}
		}

		return output.toString();
	}

	public String compressLine(String line)
	{
		String[] tokens = line.split("\\s+");
		ArrayList<String> outTokens = new ArrayList<String>();
		int i = 0;

		while(i < tokens.length)
		{
			String bestAcronym = null;
			int bestLen = 0;

			for(String acronym : pairs.keySet())
			{
				String expression = pairs.get(acronym);
				String[] words = expression.split("\\s+");

				if(i + words.length > tokens.length)
				{
					continue;
				}

				boolean matches = true;
				for(int j = 0; j < words.length; j++)
				{
					if(!tokens[i + j].equals(words[j]))
					{
						matches = false;
						break;
					}
				}

				if(matches && words.length > bestLen)
				{
					bestLen = words.length;
					bestAcronym = acronym;
				}
			}

			if(bestAcronym != null)
			{
				outTokens.add(bestAcronym);
				i += bestLen;
			}
			else
			{
				outTokens.add(tokens[i]);
				i++;
			}
		}

		return String.join(" ", outTokens);
	}

	public String toString()
	{
		return pairs.toString().replaceAll("\\, ","\n");
	}
}
