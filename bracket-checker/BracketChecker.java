import java.util.Scanner;
import java.util.Stack;

public class BracketChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bracket Checker ===");
        System.out.println("括弧の対応をチェックします。");
        System.out.print("文字列を入力してください: ");

        String input = scanner.nextLine();

        if (isValid(input)) {
            System.out.println("OK: 括弧は正しく対応しています。");
        } else {
            System.out.println("NG: 括弧の対応が正しくありません。");
        }

        scanner.close();
    }

    private static boolean isValid(String text) {
        Stack<Character> stack = new Stack<Character>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.empty()) {
                    return false;
                }

                char open = stack.pop();

                if (!isPair(open, ch)) {
                    return false;
                }
            }
        }

        return stack.empty();
    }

    private static boolean isPair(char open, char close) {
        if (open == '(' && close == ')') {
            return true;
        }

        if (open == '{' && close == '}') {
            return true;
        }

        if (open == '[' && close == ']') {
            return true;
        }

        return false;
    }

}