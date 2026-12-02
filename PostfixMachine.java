
import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter postfix expression: ");
        String input = sc.nextLine();

        // Remove spaces
        input = input.replace(" ", "");

        boolean end = false;

        for (int i = 0; i < input.length(); i++) {

            char ch = input.charAt(i);

            if (ch == ';') {
                end = true;
                break;
            }

            else if (ch == '+' || ch == '-' ||
                     ch == '*' || ch == '/') {

                int num2 = stack.pop();
                int num1 = stack.pop();

                int result = 0;

                if (ch == '+')
                    result = num1 + num2;

                else if (ch == '-')
                    result = num1 - num2;

                else if (ch == '*')
                    result = num1 * num2;

                else if (ch == '/')
                    result = num1 / num2;

                stack.push(result);
            }

            else if (Character.isDigit(ch)) {
                stack.push(Character.getNumericValue(ch));
            }
        }

        if (end && stack.size() == 1) {
            System.out.println(stack.pop());
        }

        else {
            System.out.println("ERROR: Invalid expression");
        }

    }
}
