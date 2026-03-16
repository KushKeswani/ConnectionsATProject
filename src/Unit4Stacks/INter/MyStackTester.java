package Unit4Stacks.INter;

public class MyStackTester {
public static void main(String args[])
{
ArrayListStack tc = new ArrayListStack();
// System.out. println(tc.pop());
// System.out. println(tc.peek());
System.out.println(tc.push("quarter"));
System.out.println(tc.push("dime"));
System.out.println(tc.push("nickel"));
System.out.println(tc.push("penny"));
System.out.println( "toString() " + tc);
System.out.println( "peek() " + tc.peek());
System.out.println( "search for dime " + tc.search("dime"));
System.out.println( "search for euro " + tc.search("euro"));
System.out.println( "Size " + tc.size());
System.out.println("pop() and isEmpty()");
while (!tc.isEmpty())
System.out.println(tc.pop());
}
}




/*
What should happen with the initial calls when the stack is empty?
quarter
dime
nickel
penny
toString() [quarter, dime, nickel, penny]
peek() penny
search for dime 3
search for euro -1
Size 4
pop() and isEmpty()
penny
nickel
dime
quarter
*/
