package stacks;

import static java.lang.System.*;

public class StackTestRunner
{
	public static void main ( String[] args )
	{
        String x = "a b c d e f g h i";
        String y = "1 2 3 4 5 6 7 8 9 10";
        String z = "# $ % ^ * ( ) ) _";

		StackTest one = new StackTest(x);	
        System.out.println();
        one.popEmAll();

        System.out.println("\n\n");
        StackTest two = new StackTest(y);	
        System.out.println();
        two.popEmAll();

        System.out.println("\n\n");
        StackTest three = new StackTest(z);	
        System.out.println();
        three.popEmAll();
	}
}