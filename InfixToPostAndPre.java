import java.util.Stack;

public class InfixConversion {

    // Function to check if character is an operator
    static boolean isOperator(char c) {
        return (!Character.isLetterOrDigit(c));
    }

    // Function to get precedence of operators
    static int getPrecedence(char c) {
        switch (c) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }

    // Function to convert infix to postfix
    static String infixToPostfix(String infix) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (char c : infix.toCharArray()) {
            // If operand, add to result
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            }
            // If '(', push to stack
            else if (c == '(') {
                stack.push(c);
            }
            // If ')', pop until '('
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                stack.pop();
            }
            // Operator
            else {
                while (!stack.isEmpty() && getPrecedence(c) <= getPrecedence(stack.peek())) {
                    result.append(stack.pop());
                }
                stack.push(c);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }

    // Function to reverse a string and swap brackets
    static String reverse(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            if (c == '(') result.append(')');
            else if (c == ')') result.append('(');
            else result.append(c);
        }
        return result.toString();
    }

    // Function to convert infix to prefix
    static String infixToPrefix(String infix) {
        // Step 1: Reverse infix
        String reversed = reverse(infix);

        // Step 2: Convert reversed infix to postfix
        String postfix = infixToPostfix(reversed);

        // Step 3: Reverse postfix to get prefix
        return new StringBuilder(postfix).reverse().toString();
    }

    public static void main(String[] args) {
        String infix = "(A-B/C)*(A/K-L)";
        System.out.println("Infix Expression: " + infix);

        String postfix = infixToPostfix(infix);
        System.out.println("Postfix Expression: " + postfix);

        String prefix = infixToPrefix(infix);
        System.out.println("Prefix Expression: " + prefix);
    }
}