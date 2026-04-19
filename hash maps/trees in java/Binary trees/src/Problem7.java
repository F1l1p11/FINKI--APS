import java.util.Scanner;

public class Problem7 {
    static BNode<Integer> insert(BNode<Integer> node, int value) {
        if (node == null) return new BNode<>(value);

        if (value < node.info)
            node.left = insert(node.left, value);
        else if (value > node.info)
            node.right = insert(node.right, value);

        return node;
    }

    static int countSmaller(BNode<Integer> node, int value) {
        if (node == null) return 0; // base case

        int count = 0;

        if (node.info < value) count = 1; // current node counts if smaller

        // recursively count in left and right subtrees
        count += countSmaller(node.left, value);
        count += countSmaller(node.right, value);

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        BTree<Integer> tree = new BTree<>();

        for (int i = 0; i < n + m; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            String cmd = data[0];
            int value = Integer.parseInt(data[1]);

            if (i == 0) {
                tree.makeRoot(value);
            }

            if (cmd.equals("insert")) {
                tree.root = insert(tree.root, value);
            }

            else if (cmd.equals("ask")) {
                int temp = countSmaller(tree.root, value);
                System.out.println(temp);
                System.out.println(tree.problemSeventh(tree.root,value));
            }
        }
    }
}