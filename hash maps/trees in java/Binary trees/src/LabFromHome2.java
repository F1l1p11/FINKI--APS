import java.util.Scanner;
public class LabFromHome2 {

    static BNode<Integer> something (BNode<Integer> node, int value) {
        if (node == null) {
            return new  BNode<>(value);
        }
        if (node.info > value) {
            node.left = something(node.left, value);
        }
        if (node.info < value) {
            node.right = something(node.right, value);
        }
        return node;
    }

    static void something1 (BNode<Integer> node, int level) {
        if (node == null) {
            return;
        }

        something1(node.left, level + 1);

        for (int i = 0; i < level; i++) {
            System.out.print("   ");
        }
        System.out.println(node.info);

        something1(node.right, level + 1);
    }
    static int sum = 0;
    static void something2 (BNode<Integer> node) {
        if (node == null) {
            return;
        }

        something2(node.left);
        sum += node.info;
        node.info = sum;
        something2(node.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        BTree<Integer> tree = new BTree<>();

        for (int i = 0; i < n; i++) {
            int input =  sc.nextInt();

            tree.root = something(tree.root, input);
        }
            something2(tree.root);
            something1(tree.root, 0);
    }
}