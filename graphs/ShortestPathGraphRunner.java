import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class ShortestPathGraphRunner
{
	public static void main( String[] args ) throws IOException
	{
		Scanner file = new Scanner(new File("graph2.dat"));
		int howManyTimes = Integer.parseInt(file.nextLine().trim());
		for (int x = 0; x < howManyTimes; x++)
		{
			String connectionLine = file.nextLine();
			String query = file.nextLine().trim();
			ShortestPathGraph g = new ShortestPathGraph(connectionLine);
			String src = String.valueOf(query.charAt(0));
			String dst = String.valueOf(query.charAt(1));
			g.check(src, dst, src, 0);
			if (g.yayOrNay)
				out.println(src + " connects to " + dst + " == yes in " + g.shortest + " steps");
			else
				out.println(src + " connects to " + dst + " == no");
		}
		file.close();
	}
}
