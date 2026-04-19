import java.util.Scanner;

public class lab2Something {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            if (i == 0) {
                tree.insert(m);
            } else {
                tree.insert(m);
            }
        }
        int p = sc.nextInt();
        int q = sc.nextInt();
        int k = sc.nextInt();

        BNode<Integer>something = tree.findNode(tree.getRoot(),p,q);
        int res = tree.calculateSum(something,k);
        System.out.println(res);
    }
}
