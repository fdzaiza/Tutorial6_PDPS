
import java.util.Scanner;
import java.util.Stack;

class UndoEditor {

    Stack<String> textStack;
    Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    // Add a word
    public void addText(String word) {
        textStack.push(word);
    }

    // Remove the last word
    public String undo() {

        if (textStack.isEmpty()) {
            return null;
        }

        String word = textStack.pop();
        undoStack.push(word);

        return word;
    }

    // Display undo history
    public void displayUndoHistory() {

        for (String word : undoStack) {
            System.out.print(word + " ");
        }

        System.out.println();
    }

    // Display final sentence
    public void displayFinalSentence() {

        for (String word : textStack) {
            System.out.print(word + " ");
        }

        System.out.println();
    }
}

public class MyUndoEditor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        boolean nothing = false;

        while (true) {

            String word = sc.nextLine();

            if (word.equals("EXIT")) {
                break;
            }

            else if (word.equalsIgnoreCase("UNDO")) {

                String removed = editor.undo();

                if (removed == null) {
                    nothing = true;
                }
            }

            else {
                editor.addText(word);
            }
        }

        System.out.println();

        if (nothing) {
            System.out.println("Nothing to undo.");
        }

        System.out.println("Final sentence:");
        editor.displayFinalSentence();

        System.out.println("Undo history:");
        editor.displayUndoHistory();

        sc.close();
    }
}
