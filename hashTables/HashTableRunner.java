import java.util.LinkedList;
import java.util.Scanner;
import java.io.File;
import static java.lang.System.*;

public class HashTableRunner
{
  public static void main ( String[] args )
  {
		try{
			HashTable ht = new HashTable();

			Scanner sc = new Scanner(new File("words.txt"));
			int count = sc.nextInt();
			for (int i = 0; i < count; i++)
				ht.add(new Word(sc.next()));
			sc.close();

			System.out.print(ht);
		}
		catch(Exception e)
		{
			System.out.println("Issue");
		}
  }
}
