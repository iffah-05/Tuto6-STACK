
import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Integer> stack = new Stack<Integer>();

        System.out.print("Enter postfix expression: ");
        String expression = input.nextLine();

        String[] tokens = expression.split(" ");

        for (int i = 0; i < tokens.length; i++) {
            String ch = tokens[i];

            if (ch.equals(";")) {
                break;
            }
            else if (ch.matches("[0-9]+")) {
                stack.push(Integer.parseInt(ch));
            }
            else {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = 0;

                if (ch.equals("+")) {
                    result = operand1 + operand2;
                }
                else if (ch.equals("-")) {
                    result = operand1 - operand2;
                }
                else if (ch.equals("*")) {
                    result = operand1 * operand2;
                }
                else if (ch.equals("/")) {
                    result = operand1 / operand2;
                }

                stack.push(result);
            }
        }

        System.out.println("Result: " + stack.pop());
    }
}
