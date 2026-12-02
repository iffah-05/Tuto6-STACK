
import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolCheckerr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Character> stack = new Stack<Character>();

        System.out.print("Enter symbols: ");
        String str = input.nextLine();

        if (!str.trim().endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        boolean balanced = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == ';') {
                break;
            }
            else if (ch == '(' || ch == '[') {
                stack.push(ch);
            }
            else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            balanced = false;
        }

        if (balanced) {
            System.out.println("Balance");
        }
        else {
            System.out.println("Unbalance");
        }
    }
}
