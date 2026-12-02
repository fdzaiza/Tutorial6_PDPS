
import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.print("Enter expression: ");
        String input = sc.nextLine();

        boolean balanced = true;
        boolean end = input.trim().endsWith(";");

        if (end) {

            for (int i = 0; i < input.length(); i++) {

                char ch = input.charAt(i);

                if (ch == '(' || ch == '[') {
                    stack.push(ch);
                }

                else if (ch == ')' || ch == ']') {

                    if (stack.isEmpty()) {
                        balanced = false;
                        break;
                    }

                    char open = stack.pop();

                    if ((ch == ')' && open != '(') ||
                        (ch == ']' && open != '[')) {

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
            } else {
                System.out.println("Unbalance");
            }

        } else {
            System.out.println("ERROR: no END OF STRING in the expression");
        }

    }
}
