import java.util.Scanner;

public class Lab1Something {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int i = 0; i < n; i++) {
            tree.insert(sc.nextInt());
        }
        tree.transformTree();
        tree.printTreeWithIndent();
    }
}
