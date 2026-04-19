import java.util.Scanner;
import java.util.Stack;

public class lab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<String> stack = new Stack<>();

        while (true) {
            String line = sc.nextLine();

            if (line.equals("x")) {
                break;
            }

            if (!line.startsWith("end")) {
                stack.push(line);
            } else {
                if (stack.isEmpty()) {
                    System.out.println("Invalid");
                    return;
                }

                String temp = "end" + stack.peek();

                if (!temp.equals(line)) {
                    System.out.println("Invalid");
                    return;
                }

                stack.pop();
            }
        }

        if (stack.isEmpty()) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}