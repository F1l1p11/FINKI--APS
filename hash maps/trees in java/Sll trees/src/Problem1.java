//import java.util.Scanner;
//
//public class Problem1 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int q = sc.nextInt();
//
//        sc.nextLine();
//
//        OBHT<Integer, Tree.Node<Integer>> map = new OBHT<>((n+q)*2);
//        SLLTree<Integer> tree = new SLLTree<>();
//
//        for (int i = 0; i < n + q; i++) {
//            String line = sc.nextLine();
//            String[] data = line.split(" ");
//
//            String cmd = data[0];
//
//            if (cmd.equals("root")) {
//                int r = Integer.parseInt(data[1]);
//                tree.makeRoot(r);
//                map.insert(r, tree.root());
//            }
//
//            else if (cmd.equals("add")) {
//                int parentIndex = Integer.parseInt(data[1]);
//                int childIndex  = Integer.parseInt(data[2]);
//
//                int bucket = map.search(parentIndex);
//                Tree.Node<Integer> parentNode = map.getBucket(bucket).value;
//                Tree.Node<Integer> newChild = tree.addChild(parentNode, childIndex);
//                map.insert(childIndex, newChild);
//            }
//
//            else if (cmd.equals("ask")) {
//                int parentIndex = Integer.parseInt(data[1]);
//                int bucket = map.search(parentIndex);
//                Tree.Node<Integer> parentNode = map.getBucket(bucket).value;
//                int number = tree.countLeavesSubtree(parentNode);
//                int numberMy = tree.firstProblem(parentNode);
//                System.out.println(number);
//                System.out.println(numberMy);
//            }
//        }
//    }
//}
import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        sc.nextLine();

        SLLTree<Integer> tree = new SLLTree<>();

        for (int i = 0; i < n + q; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");

            String cmd = data[0];

            if (cmd.equals("root")) {
                int r = Integer.parseInt(data[1]);
                tree.makeRoot(r);
            }

            else if (cmd.equals("add")) {
                int parentIndex = Integer.parseInt(data[1]);
                int childIndex  = Integer.parseInt(data[2]);

                Tree.Node<Integer> parentNode = tree.find(tree.root(),parentIndex,null);
                tree.addChild(parentNode, childIndex);
            }

            else if (cmd.equals("ask")) {
                int parentIndex = Integer.parseInt(data[1]);
                Tree.Node<Integer> parentNode = tree.find(tree.root(),parentIndex,null);
                int number = tree.countLeavesSubtree(parentNode);
                int numberMy = tree.firstProblem(parentNode);
                System.out.println(number);
                System.out.println(numberMy);
            }
        }
    }
}