package Unit4Stacks.STACK;

import java.util.Stack;

//StackMethods tester with output
public class StackMethodsTester{
public static void main(String[] args) {

System.out.println("46= " + StackMethods.convertToBinary(46)); //101110
System.out.println("122= " + StackMethods.convertToBinary(122)); //1111010

Stack<String> t = new Stack<String>();
t.push("A");
t.push("B");
t.push("C");
t.push("D");
t.push("E");
System.out.println("Original t:" + t);
Stack<String> tClone = (Stack<String>) t.clone();
Stack<String> tClone2 = (Stack<String>) t.clone();
Stack<String> u = new Stack<String>();
u.push("F");
u.push("G");
u.push("H");
System.out.println("Original u:" + u);
Stack<String> uClone = (Stack<String>) u.clone();
System.out.println("Combine(t,u): " + StackMethods.combine(t, u)); //[A, B, C, D, E, F, G, H]
System.out.println("alternate(t,u): " + StackMethods.alternate(tClone, uClone)); //[E, H, D, G, C, F, B, A]
System.out.println("RemoveEveryOther t: " + StackMethods.removeEveryOther(tClone2)); //B D
Stack<Integer> z = new Stack<Integer>();
z.push(10);
z.push(20);
z.push(3);
z.push(7);
z.push(11);
System.out.println("Original z:" + z);
System.out.println("Average z: " + StackMethods.getAverage(z)); //10.2
Stack<String> v = new Stack<String>();
v.push("Z");
v.push("Y");
v.push("X");
v.push("W");
v.push("V");
Stack<String> vClone = (Stack<String>) v.clone();
Stack<String> vClone2 = (Stack<String>) v.clone();
System.out.println("Original v:" + v);
System.out.println("Reverse:" + StackMethods.reverse(v)); //V W X Y Z
System.out.println("Alphabetical?:" + StackMethods.isAlphabetical(vClone)); //True
System.out.println("Palindrome?:" + StackMethods.isPalindrome(vClone2)); //False
Stack<String> y = new Stack<String>();
y.push("R");
y.push("A");
y.push("C");
y.push("E");
y.push("C");
y.push("A");
y.push("R");
Stack<String> yClone = (Stack<String>) y.clone();

System.out.println("Original y:" + y);
System.out.println("Alphabetical?:" + StackMethods.isAlphabetical(y)); //False
System.out.println("Palindrome?:" + StackMethods.isPalindrome(yClone)); //True

}
}

/*
46= 101110
122= 1111010
Original t:[A, B, C, D, E]
Original u:[F, G, H]
Combine(t,u): [A, B, C, D, E, F, G, H]
alternate(t,u): [E, H, D, G, C, F, B, A]
RemoveEveryOther t: [B, D]
Original z:[10, 20, 3, 7, 11]
Average z: 10.2
Original v:[Z, Y, X, W, V]
Reverse:[V, W, X, Y, Z]
Alphabetical?:true
Palindrome?:false
Original y:[R, A, C, E, C, A, R]
Alphabetical?:false
Palindrome?:true
*/