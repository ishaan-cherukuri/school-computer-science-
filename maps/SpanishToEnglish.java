import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import static java.lang.System.*;

public class SpanishToEnglish
{
	private Map<String,String> pairs;

	public SpanishToEnglish()
	{
		pairs = new TreeMap<String,String>();

		try
		{
			Scanner file = new Scanner(new File("spantoeng.txt"));
			int size = file.nextInt();
			file.nextLine();

			for(int i = 0; i < size; i++)
			{
				String spanish = file.next();
				String english = file.next();
				pairs.put(spanish, english);
			}

			file.close();
		}
		catch(FileNotFoundException e)
		{
			out.println("File not found: spantoeng.txt");
		}

	}

	public void putEntry(String entry)
	{
		String[] list = entry.split(" ");
        String spanish = list[0];
        String english = list[1];

        pairs.put(spanish, english);

	}

	public String translate(String sent)
	{
		// ASK MCANN ABOUT SCANNER CHOP
		Scanner chop = new Scanner(sent);
		String output ="";
        output += pairs.get(sent);
        return output;

	}

	public String toString()
	{
		return pairs.toString().replaceAll("\\,","\n");
	}
}