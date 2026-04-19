//import java.util.Scanner;
//
//public class Problem2 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        int m = sc.nextInt();
//        sc.nextLine();
//
//        BTree<String> tree = new BTree<>();
//        OBHT<String,BNode<String>> map = new OBHT<>((n+m)*2);
//
//        for (int i = 0; i < n + m; i++) {
//            String input = sc.nextLine();
//            String[] data = input.split(" ");
//            if (data[0].equals("root")) {
//                tree.makeRoot(data[1]);
//                map.insert(data[1], tree.root);
//            }
//
//            else if (data[0].equals("add")) {
//                String parentName = data[1];
//                String childName = data[2];
//                String side = data[3];
//
//                int index = map.search(parentName);
//                BNode<String> parent = map.getBucket(index).value;
//
//                int where = side.equals("LEFT") ? BNode.LEFT : BNode.RIGHT;
//
//                BNode<String> child = tree.addChild(parent, where, childName);
//
//                map.insert(childName, child);
//            }
//
//            else if (data[0].equals("ask")) {
//                String nodeName = data[1];
//                int index = map.search(nodeName);
//
//                BNode<String> node = map.getBucket(index).value;
//
//                System.out.println(tree.internalNodesSubtree(node));
//                System.out.println(tree.problemSecond(node));
//            }
//        }
//    }
//}
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        BTree<String> tree = new BTree<>();

        for (int i = 0; i < n + m; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            if (data[0].equals("root")) {
                tree.makeRoot(data[1]);
            }

            else if (data[0].equals("add")) {
                String parentName = data[1];
                String childName = data[2];
                String side = data[3];

                BNode<String> parent = tree.find(tree.root,parentName,null);

                int where = side.equals("LEFT") ? BNode.LEFT : BNode.RIGHT;

                tree.addChild(parent, where, childName);

            }

            else if (data[0].equals("ask")) {
                String nodeName = data[1];

                BNode<String> node = tree.find(tree.root,nodeName,null);

                System.out.println(tree.internalNodesSubtree(node));
                System.out.println(tree.problemSecond(node));
            }
        }
    }
}