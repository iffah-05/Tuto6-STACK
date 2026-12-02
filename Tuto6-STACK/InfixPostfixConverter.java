
import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<String> stack = new Stack<String>();

        System.out.print("Enter infix expression: ");
        String expression = input.nextLine();

        String output = "";
        String[] tokens = expression.split(" ");

        for (int i = 0; i < tokens.length; i++) {
            String ch = tokens[i];

            if (ch.matches("[0-9]+")) {
                output = output + ch + " ";
            }
            else if (ch.equals("(")) {
                stack.push(ch);
            }
            else if (ch.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output = output + stack.pop() + " ";
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            else {
                while (!stack.isEmpty() &&
                       !stack.peek().equals("(") &&
                       (stack.peek().equals("*") ||
                        stack.peek().equals("/") ||
                        ch.equals("+") || ch.equals("-"))) {
                    output = output + stack.pop() + " ";
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            output = output + stack.pop() + " ";
        }

        System.out.println("Postfix expression: " + output.trim());
    }
}
