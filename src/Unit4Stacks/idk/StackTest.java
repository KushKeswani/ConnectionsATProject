package Unit4Stacks.idk;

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
	
	public void setStack(String line)
	{
		stack = new Stack<String>();
		if (line != null && !line.isEmpty()) {
			String[] tokens = line.split(" ");
			for (String token : tokens) {
				stack.push(token);
			}
		}
	}

	public void popEmAll()
	{
		System.out.println("popping all items from the stack");
		while(!stack.isEmpty())
			System.out.print(stack.pop() + " ");
		System.out.println();
		System.out.println();
	}

	//add a toString
	public String toString(){
String str = stack.toString();
return str;
	}
}
