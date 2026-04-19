import java.util.Scanner;

public class labFromHome {

    static int countSomething(Tree.Node<String> node) {
        SLLTree<String>.SLLNode<String> n = (SLLTree<String>.SLLNode<String>) node;

        if (n.firstChild == null)
            return 1; // leaf

        int counter = 0;
        SLLTree<String>.SLLNode<String> child = n.firstChild;

        while (child != null) {
            counter += countSomething(child);
            child = child.sibling;
        }

        return counter;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SLLTree<String> tree = new SLLTree<>();
        OBHT<String, Tree.Node<String>> map = new OBHT<>(n*2);

        for (int i = 0; i < n; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            String parentName = data[0];

            if (i == 0) {
                tree.makeRoot(parentName);
                map.insert(parentName, tree.root());
            } else {
                String childName = data[1];
                int index = map.search(parentName);
                Tree.Node<String> parentNode = map.getBucket(index).value;

                Tree.Node<String> childNode = tree.addChild(parentNode, childName);
                map.insert(childName, childNode);
            }
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String input = sc.nextLine();
            Tree.Node<String> searchNode = map.getBucket(map.search(input)).value;

            int something = countSomething(searchNode);
            System.out.println(something);
        }
    }
}