import java.util.Scanner;
import java.util.Stack;
public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<String> array = new Stack<>();

        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();

            if (line.startsWith("/begin")) {
                array.push(line);
            } else {
                if (array.isEmpty()) {
                    System.out.println("false");
                    return;
                }

                String temp = array.peek().replace("/begin","");
                temp = "/end" + temp;

                if (!temp.equals(line)) {
                    System.out.println("false");
                    return;
                }

                array.pop();
            }
        }

        if (array.isEmpty()) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
//import java.util.Scanner;
//import java.util.Stack;
//public class second {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Stack<String> array = new Stack<>();
//
//        int n = sc.nextInt();
//        sc.nextLine();
//        for (int i = 0; i < n; i++) {
//            String line = sc.nextLine();
//
//            if (line.startsWith("/begin")) {
//                String tag = line.substring("/begin".length());
//                array.push(tag);
//            } else {
//                if (array.isEmpty()) {
//                    System.out.println("false");
//                    return;
//                }
//
//                String temp = line.substring("/end".length());
//
//                if (!temp.equals(array.peek())) {
//                    System.out.println("false");
//                    return;
//                }
//
//                array.pop();
//            }
//        }
//
//        if (array.isEmpty()) {
//            System.out.println("true");
//        } else {
//            System.out.println("false");
//        }
//    }
//}
