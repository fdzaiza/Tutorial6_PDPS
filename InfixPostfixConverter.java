
import java.util.Stack;
import java.util.Scanner;

public class InfixPostfixConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<String> stack = new Stack<>();

        System.out.print("Enter expression: ");
        String input = sc.nextLine();

        String[] tokens = input.split(" ");
        String output = "";

        for (int i = 0; i < tokens.length; i++) {

            String ch = tokens[i];

            if (ch.equals("+") || ch.equals("-") ||
                ch.equals("*") || ch.equals("/")) {

                while (!stack.isEmpty() &&
                       !stack.peek().equals("(") &&
                       (stack.peek().equals("*") ||
                        stack.peek().equals("/") ||
                        ch.equals("+") || ch.equals("-"))) {

                    output = output + stack.pop() + " ";
                }

                stack.push(ch);
            }

            else if (ch.equals("(")) {
                stack.push(ch);
            }

            else if (ch.equals(")")) {

                while (!stack.peek().equals("(")) {
                    output = output + stack.pop() + " ";
                }

                stack.pop();
            }

            else {
                output = output + ch + " ";
            }
        }

        while (!stack.isEmpty()) {
            output = output + stack.pop() + " ";
        }

        System.out.println("Postfix: " + output);

    }
}
