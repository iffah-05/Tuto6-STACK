import java.util.Scanner;
import java.util.Stack;

class UndoEditor {
    Stack<String> textStack;
    Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<String>();
        undoStack = new Stack<String>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }

        String word = textStack.pop();
        undoStack.push(word);

        return word;
    }

    public void displayUndoHistory() {
        for (int i = 0; i < undoStack.size(); i++) {
            System.out.print(undoStack.get(i) + " ");
        }
        System.out.println();
    }

    public void displayFinalSentence() {
        for (int i = 0; i < textStack.size(); i++) {
            System.out.print(textStack.get(i) + " ");
        }
        System.out.println();
    }
}

public class MyUndoEditor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (true) {
            String word = input.nextLine();

            if (word.equalsIgnoreCase("EXIT")) {
                break;
            } else if (word.equalsIgnoreCase("UNDO")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else {
                editor.addText(word);
            }
        }

        System.out.println("Final sentence:");
        editor.displayFinalSentence();

        System.out.println("Undo history:");
        editor.displayUndoHistory();

        input.close();
    }
}