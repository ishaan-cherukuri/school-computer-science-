import static java.lang.System.*;

public class MathSetRunner
{
	public static void main(String args[])
	{
		MathSet set1 = new MathSet("1 2 3 4 5", "4 5 6 7 8");
		out.println(set1);
		out.println("union - " + set1.union());
		out.println("intersection - " + set1.intersection());
		out.println("difference A-B - " + set1.differenceAMinusB());
		out.println("difference B-A - " + set1.differenceBMinusA());
		out.println("symmetric difference " + set1.symmetricDifference());
		out.println();

		MathSet set2 = new MathSet("10 11 12 13 14 15 16 17", "11 13 15 17 19 21 23");
		out.println(set2);
		out.println("union - " + set2.union());
		out.println("intersection - " + set2.intersection());
		out.println("difference A-B - " + set2.differenceAMinusB());
		out.println("difference B-A - " + set2.differenceBMinusA());
		out.println("symmetric difference " + set2.symmetricDifference());
		out.println();

		MathSet set3 = new MathSet("4 5 5 6 76 7 7 8 8 8 8", "23 3 4 3 5 3 53 5 46 46 4 6 5 3 4");
		out.println(set3);
		out.println("union - " + set3.union());
		out.println("intersection - " + set3.intersection());
		out.println("difference A-B - " + set3.differenceAMinusB());
		out.println("difference B-A - " + set3.differenceBMinusA());
		out.println("symmetric difference " + set3.symmetricDifference());
	}
}