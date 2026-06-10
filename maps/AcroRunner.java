import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class AcroRunner
{
	public static void main( String args[] ) throws IOException
	{
		Acronyms partA = new Acronyms("acro.txt");
		System.out.println("==== PART A MAP CONTENTS ====");
		System.out.println(partA);
		System.out.println("\n==== PART A READ LINES ====");
		printExpandedLines("acro.txt", partA);

		Acronyms partB = new Acronyms("Acronyms2.txt");
		System.out.println("\n==== PART B MAP CONTENTS ====");
		System.out.println(partB);
		System.out.println("\n==== PART B READ LINES ====");
		printCompressedLines("Acronyms2.txt", partB);
	}

	public static void printExpandedLines(String fileName, Acronyms dictionary) throws IOException
	{
		Scanner file = new Scanner(new File(fileName));
		int size = file.nextInt();
		file.nextLine();

		for(int i = 0; i < size; i++)
		{
			file.nextLine();
		}

		while(file.hasNextLine())
		{
			String line = file.nextLine();
			System.out.println(dictionary.convertLine(line));
		}

		file.close();
	}

	public static void printCompressedLines(String fileName, Acronyms dictionary) throws IOException
	{
		Scanner file = new Scanner(new File(fileName));
		int size = file.nextInt();
		file.nextLine();

		for(int i = 0; i < size; i++)
		{
			file.nextLine();
		}

		while(file.hasNextLine())
		{
			String line = file.nextLine();
			System.out.println(dictionary.compressLine(line));
		}

		file.close();
	}
}