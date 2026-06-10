import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class RelativesRunner
{
	public static void main( String args[] ) throws IOException
	{
		Relatives rel = new Relatives();
		out.println("Before fix:");
		out.print(rel);
		System.out.println();

		rel.bothWays();
		out.println("After fix:");
		out.print(rel);
		System.out.println();

		Scanner file = new Scanner(new File("relatives.txt"));
		int size = file.nextInt();
		file.nextLine();
		for (int i = 0; i < size; i++)
		{
			file.nextLine();
		}
		if (file.hasNextLine())
		{
			String person = file.nextLine().trim();
			out.println(rel.getRelatives(person));
		}
		file.close();
	}
}