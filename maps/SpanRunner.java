import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanRunner
{
	public static void main( String args[] ) throws IOException
	{
		SpanishToEnglish dictionary = new SpanishToEnglish();

		System.out.println("==== MAP CONTENTS ====");
		System.out.println(dictionary);

		Scanner file = new Scanner(new File("spantoeng.txt"));
		int size = file.nextInt();
		file.nextLine();

		for(int i = 0; i < size; i++)
		{
			file.nextLine();
		}

		while(file.hasNextLine())
		{
			String spanishSentence = file.nextLine();

			Scanner words = new Scanner(spanishSentence);
			String englishSentence = "";

			while(words.hasNext())
			{
				String spanishWord = words.next();
				englishSentence += dictionary.translate(spanishWord);

				if(words.hasNext())
				{
					englishSentence += " ";
				}
			}

			words.close();
			System.out.println(englishSentence);
		}

		file.close();
	}
}