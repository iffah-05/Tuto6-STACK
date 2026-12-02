
import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<String> stack = new Stack<String>();

        System.out.println("Enter HTML text:");
        String text = input.nextLine();

        String[] tags = text.split(" ");
        boolean balanced = true;

        for (int i = 0; i < tags.length; i++) {
            String tag = tags[i];

            if (tag.equals("<p>") || tag.equals("<b>") ||
                tag.equals("<i>") || tag.equals("<u>")) {
                stack.push(tag);
            }
            else if (tag.equals("</p>") || tag.equals("</b>") ||
                     tag.equals("</i>") || tag.equals("</u>")) {

                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }

                String top = stack.pop();

                if ((tag.equals("</p>") && !top.equals("<p>")) ||
                    (tag.equals("</b>") && !top.equals("<b>")) ||
                    (tag.equals("</i>") && !top.equals("<i>")) ||
                    (tag.equals("</u>") && !top.equals("<u>"))) {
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
            System.out.println("Not balance");
        }
    }
}
