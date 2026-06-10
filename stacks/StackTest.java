package stacks;
import java.util.Stack;
import static java.lang.System.*;

public class StackTest
{
	private Stack<String> stack;

	public StackTest()
	{
		setStack("");
	}

	public StackTest(String line)
	{
		setStack(line);
	}
	
	public void setStack(String line) {
        stack = new Stack();
        String[] x = line.split(" ");

        for (String i: x) {
            stack.push(i);
        }

        System.out.println(toString());
        
	}

	public void popEmAll() {
		System.out.println("popping all items from the stack");
        while (!stack.empty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
	}

	//add a toString
	public String toString(){
		return stack.toString();
	}
} 
    

