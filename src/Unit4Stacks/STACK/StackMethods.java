package Unit4Stacks.STACK;

import java.util.Stack;

public class StackMethods {

//Converts the int n to a String representation of its binary equivalence	
public static String convertToBinary(int n) {
	Stack<Integer> binary = new Stack<Integer>();
	while (n > 0) {
		binary.push(n % 2);
		n = n / 2;
	}
	String result = "";
	while (!binary.isEmpty()) {
		result += binary.pop();
	}
	return result;
}

	
	// return a new stack with the reverse order of the original stack.  
	//Empty the original stack
	public static Stack<String> reverse(Stack<String> x) {
		Stack<String> one = new Stack<String>();
		while (!x.isEmpty())
		{
			one.push(x.pop());
		}
		return one;
		
	}

	
	// put stack y on top of stack x.  Keep the original order of the stacks
	public static Stack<String> combine(Stack<String> x, Stack<String> y) {
		Stack<String> temp = reverse(y);
			while (!temp.isEmpty())
		{
			x.push(temp.pop());
		}
		return x;
		
		
	}

	
	// alternate elements from the top of the stacks.
	// remember that the two stacks may be of different size
	public static Stack<String> alternate(Stack<String> x, Stack<String> y) {
		Stack<String> result = new Stack<String>();
		while (!x.isEmpty() || !y.isEmpty()) {
			if (!x.isEmpty()) {
				result.push(x.pop());
			}
			if (!y.isEmpty()) {
				result.push(y.pop());
			}
		}
		return result;
	}

	
	// remove alternating elements starting with the top
	public static Stack<String> removeEveryOther(Stack<String> one){
		Stack<String> temp = new Stack<String>();
		boolean remove = true;
		while (!one.isEmpty()) {
			String element = one.pop();
			if (remove) {
				remove = false;
			} else {
				temp.push(element);
				remove = true;
			}
		}
		Stack<String> result = new Stack<String>();
		while (!temp.isEmpty()) {
			result.push(temp.pop());
		}
		return result;
	}

	// calculate the average of a stack of ints
	public static double getAverage(Stack<Integer> one) {
		double sum = 0;
		int count = 0;
		Stack<Integer> temp = new Stack<Integer>();
		while (!one.isEmpty()) {
			int element = one.pop();
			sum += element;
			count++;
			temp.push(element);
		}
		while (!temp.isEmpty()) {
			one.push(temp.pop());
		}
		return sum / count;
		
	}

	
	//determines if a stack is in alphabetical order smallest to greatest from top of stack
	public static boolean isAlphabetical(Stack<String> one) {
		Stack<String> temp = new Stack<String>();
		boolean isAlpha = true;
		if (one.isEmpty()) {
			return true;
		}
		String previous = one.pop();
		temp.push(previous);
		while (!one.isEmpty()) {
			String current = one.pop();
			temp.push(current);
			if (previous.compareTo(current) > 0) {
				isAlpha = false;
			}
			previous = current;
		}
		while (!temp.isEmpty()) {
			one.push(temp.pop());
		}
		return isAlpha;
		
	}	
	
	//determines if a stack is a palindrome 
	public static boolean isPalindrome(Stack<String> one) {
		if (one.isEmpty()) {
			return true;
		}
		Stack<String> temp = new Stack<String>();
		java.util.ArrayList<String> values = new java.util.ArrayList<String>();
		while (!one.isEmpty()) {
			temp.push(one.pop());
		}
		while (!temp.isEmpty()) {
			String val = temp.pop();
			values.add(val);
			one.push(val);
		}
		int i = 0;
		int j = values.size() - 1;
		while (i < j) {
			if (!values.get(i).equals(values.get(j))) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}	
	
	
	
}
