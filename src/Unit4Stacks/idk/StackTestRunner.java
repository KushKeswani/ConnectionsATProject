package Unit4Stacks.idk;

import static java.lang.System.*;

public class StackTestRunner
{
	public static void main ( String[] args )
	{
		String str = "a b c d e f g h i";
		StackTest one = new StackTest(str);
		System.out.println(one.toString());	
		one.popEmAll();
		
		str = "1 2 3 4 5 6 7 8 9 10";
		StackTest two = new StackTest(str);
		System.out.println(two.toString());	
		two.popEmAll();
		
		str = "# $ % ^ * ( ) ) _";
		StackTest three = new StackTest(str);
		System.out.println(three.toString());	
		three.popEmAll();
	}
}
