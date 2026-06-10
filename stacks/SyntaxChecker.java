package stacks;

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
        String x = "([{<";
        String y = ")]}>";
        String ch;

        for (int i = 0; i < exp.length(); i++ ) {
            ch = exp.charAt(i) + "";
            System.out.print(ch);
            if (x.contains(ch)) {
                symbols.push(ch);
            }
            else if (y.contains(ch)) {
                if (symbols.isEmpty()) {
                    return false;
                }
                String top = symbols.pop();
                if (x.indexOf(top) != y.indexOf(ch)) {
                    return false;
                }
            }
        }
        System.out.println();
        return symbols.isEmpty();
    }

	public String toString() {
		if (checkExpression())
			return exp + " is correct.\n";
		return exp + "is incorrect.\n";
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