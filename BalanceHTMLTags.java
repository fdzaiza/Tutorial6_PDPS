
import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<String> stack = new Stack<>();

        System.out.println("Enter HTML text:");
        String input = sc.nextLine();

        boolean balanced = true;

        for (int i = 0; i < input.length(); i++) {

            if (input.charAt(i) == '<') {

                int end = input.indexOf('>', i);

                if (end == -1) {
                    balanced = false;
                    break;
                }

                String tag = input.substring(i, end + 1);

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

                    String open = stack.pop();

                    if (!tag.equals("</" +
                        open.substring(1, open.length() - 1) + ">")) {

                        balanced = false;
                        break;
                    }
                }

                i = end;
            }
        }

        if (!stack.isEmpty()) {
            balanced = false;
        }

        if (balanced) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }

    }
}
