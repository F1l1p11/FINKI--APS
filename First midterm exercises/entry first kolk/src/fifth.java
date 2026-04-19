//import java.util.*;
//
//public class fifth {
//    static class Function {
//        String name;
//        int calls;
//
//        Function(String name) {
//            this.name = name;
//            this.calls = 0;
//        }
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = Integer.parseInt(sc.nextLine());
//
//        Stack<Function> stack = new Stack<>();
//        List<Function> allFunctions = new ArrayList<>();
//
//        for (int i = 0; i < n; i++) {
//            String line = sc.nextLine().trim();
//
//            if (line.startsWith("Call")) {
//                String funcName = line.substring(5);
//                Function newFunc = new Function(funcName);
//
//                if (!stack.isEmpty()) {
//                    stack.peek().calls++; // caller adds one call
//                }
//
//                stack.push(newFunc);
//                allFunctions.add(newFunc);
//            } else if (line.equals("Return")) {
//                if (!stack.isEmpty()) {
//                    stack.pop();
//                }
//            }
//        }
//
//        // Find the function with the most calls
//        String maxFunc = "";
//        int maxCalls = 0;
//
//        for (Function f : allFunctions) {
//            if (f.calls > maxCalls) {
//                maxCalls = f.calls;
//                maxFunc = f.name;
//            }
//        }
//
//        System.out.println(maxFunc + " " + maxCalls);
//    }
//}
import java.util.*;

public class fifth {
    static class Function {
        String name;
        int calls;

        Function(String name) {
            this.name = name;
            this.calls = 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Stack<Function> stack = new Stack<>();
        String maxFunc = "";
        int maxCalls = 0;
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();

            if (line.startsWith("Call")) {
                String funcName = line.substring(5);
                Function newFunc = new Function(funcName);

                if (!stack.isEmpty()) {
                    stack.peek().calls++; // caller adds one call
                }

                stack.push(newFunc);
            } else if (line.equals("Return")) {
                if (!stack.isEmpty()) {
                    if (stack.peek().calls > maxCalls) {
                        maxCalls = stack.peek().calls;
                        maxFunc = stack.peek().name;
                    }
                    stack.pop();
                }
            }
        }

        System.out.println(maxFunc + " " + maxCalls);
    }
}
