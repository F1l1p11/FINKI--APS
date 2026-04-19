import java.util.Scanner;

public class Problem6 {
    static BNode<Integer> insert(BNode<Integer> node, int value) {
        if (node == null) return new BNode<>(value);

        if (value < node.info)
            node.left = insert(node.left, value);
        else if (value > node.info)
            node.right = insert(node.right, value);

        return node;
    }

    static int find(BNode<Integer> node, int value, int counter) {
        if (node == null) {
            return -1;
        }
        if (value == node.info) {
            return counter;
        }
        if (value < node.info) {
            return find(node.left, value, counter + 1);
        }
        return find(node.right, value, counter + 1);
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
                int temp = find(tree.root, value, 1);
                System.out.println(temp);
                System.out.println(tree.problemSixth(tree.root,value,1));
            }
        }
    }
}