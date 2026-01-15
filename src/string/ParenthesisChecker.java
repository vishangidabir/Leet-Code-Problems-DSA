package string;

import java.util.Stack;

public class ParenthesisChecker {
    public static void main(String[] args) {
        String str = "[{()}]";
        System.out.println(isBalanced(str)); // Simplified print
    }

    private static boolean isBalanced(String str) {
        Stack<Character> characterStack = new Stack<>();

        // FIX 1: Loop through the input string 'str', not the empty stack
        for (char c : str.toCharArray()) {
            if (c == '{' || c == '(' || c == '[') {
                characterStack.push(c);
            } else if (c == '}' || c == ')' || c == ']') {

                // FIX 2: Check if stack is empty before peeking
                // If we have a closing bracket but no opening one, it's false
                if (characterStack.isEmpty()) {
                    return false;
                }

                char top = characterStack.peek();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
                characterStack.pop();
            }
        }
        // FIX 3: It is balanced only if the stack is empty at the end
        return characterStack.isEmpty();
    }
}