
import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter postfix expression: ");
        String input = sc.nextLine();

        String[] tokens = input.split(" ");

        boolean end = false;

        for (int i = 0; i < tokens.length; i++) {

            String ch = tokens[i];

            if (ch.equals(";")) {
                end = true;
                break;
            }

            else if (ch.equals("+") || ch.equals("-") ||
                     ch.equals("*") || ch.equals("/")) {

                int num2 = stack.pop();
                int num1 = stack.pop();

                int result = 0;

                if (ch.equals("+"))
                    result = num1 + num2;

                else if (ch.equals("-"))
                    result = num1 - num2;

                else if (ch.equals("*"))
                    result = num1 * num2;

                else if (ch.equals("/"))
                    result = num1 / num2;

                stack.push(result);
            }

            else {
                stack.push(Integer.parseInt(ch));
            }
        }

        if (end) {
            System.out.println(stack.pop());
        } else {
            System.out.println("ERROR: no END OF STRING in the expression");
        }

    }
}
