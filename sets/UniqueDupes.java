import java.util.Set;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.ArrayList;
import static java.lang.System.*;

public class UniqueDupes
{
	public static Set<String> getUniques(String input)
	{
		String[] x = input.split(" ");
		Set<String> uniques = new TreeSet<String>();
		for (String token: x) {
			uniques.add(token);
		}
		return uniques;
	}

	public static Set<String> getDupes(String input)
	{
		String[] x = input.split(" ");
		Set<String> uniques = new TreeSet<String>();
		Set<String> res = new TreeSet<String>();
		for (String token: x) {
			if (uniques.add(token) == false) {
				res.add(token);
			}

		}
		return res;
	}
}