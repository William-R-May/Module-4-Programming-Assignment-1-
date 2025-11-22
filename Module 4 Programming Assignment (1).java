import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class MatchGroupingSymbols {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java MatchGroupingSymbols filename");
            System.exit(1);
        }

        String filename = args[0];
        try (Scanner input = new Scanner(new File(filename))) {
            Stack<Character> stack = new Stack<>();
            boolean isValid = true;

            while (input.hasNextLine()) {
                String line = input.nextLine();
                for (char ch : line.toCharArray()) {
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    } else if (ch == ')' || ch == '}' || ch == ']') {
                        if (stack.isEmpty()) {
                            isValid = false;
                            break;
                        }
                        char open = stack.pop();
                        if (!matches(open, ch)) {
                            isValid = false;
                            break;
                        }
                    }
                }
                if (!isValid) break;
            }

            if (isValid && stack.isEmpty()) {
                System.out.println("The file has correct pairs of grouping symbols.");
            } else {
                System.out.println("The file has incorrect grouping symbols.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
