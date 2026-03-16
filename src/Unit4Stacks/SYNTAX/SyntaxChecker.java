package Unit4Stacks.SYNTAX;

import java.util.Stack;

public class SyntaxChecker {
	private String exp;
	private Stack<String> symbols;

	//Constructor holds the original expression
	//and a stack to hold each element
	public SyntaxChecker(String s) {

		exp = s;
		symbols = new Stack<String>();
	}

	public boolean checkExpression() {
		/**returns 'true' if balance of symbols is correct
		   returns 'false if balance of symbols is incorrect
		*/
		symbols.clear();
		String[] chars = splitExpression(exp);
		
		for (String ch : chars) {
			if (ch.equals("{") || ch.equals("[") || ch.equals("<") || ch.equals("(")) {
				symbols.push(ch);
			}
			else if (ch.equals("}") || ch.equals("]") || ch.equals(">") || ch.equals(")")) {
				if (symbols.isEmpty()) {
					return false;
				}
				
				String top = symbols.pop();
				
				if (ch.equals("}") && !top.equals("{")) {
					return false;
				}
				if (ch.equals("]") && !top.equals("[")) {
					return false;
				}
				if (ch.equals(">") && !top.equals("<")) {
					return false;
				}
				if (ch.equals(")") && !top.equals("(")) {
					return false;
				}
			}
		}
		
		return symbols.isEmpty();
	}

	public String toString() {
		if (checkExpression())
			return exp + " is correct.\n";
		return exp + " is incorrect.\n";
	}

	
	public String[] splitExpression(String expression){
		String[] list = expression.split("");
		return list;
	}
	
	public static void main(String[] args) {
		SyntaxChecker test = new SyntaxChecker("(abc(*def)");
		System.out.println(test);

		SyntaxChecker test2 = new SyntaxChecker("[{}]");
		System.out.println(test2);

		SyntaxChecker test3 = new SyntaxChecker("][");
		System.out.println(test3);

		SyntaxChecker test4 = new SyntaxChecker("[{<()>}]");
		System.out.println(test4);

		SyntaxChecker test5 = new SyntaxChecker("{<html[value=4]*(12)>{$x}}");
		System.out.println(test5);

		SyntaxChecker test6 = new SyntaxChecker("[one]<two>{three}(four)");
		System.out.println(test6);

		SyntaxChecker test7 = new SyntaxChecker("car(cdr(a)(b)))");
		System.out.println(test7);

		SyntaxChecker test8 = new SyntaxChecker("car(cdr(a)(b))");
		System.out.println(test8);

		SyntaxChecker test9 = new SyntaxChecker("[{]}");
		System.out.println(test9);
	}
}
