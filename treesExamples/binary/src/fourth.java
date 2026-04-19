import java.util.Scanner;

public class fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q =  sc.nextInt();
        sc.nextLine();
        BTree<String> tree = new BTree<>();
        for (int i = 0; i < n + q; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            if (data[0].equals("root")) {
                tree.makeRoot(data[1]);
            } else if (data[0].equals("add")) {
                BNode<String> parent = tree.find(tree.root,data[1],null);
                int where = data[3].equals("LEFT") ? BNode.LEFT : BNode.RIGHT;
                tree.addChild(parent,where,data[2]);
            } else {
                int number = tree.fourthProblem(tree.find(tree.root,data[1],null));
                System.out.println(number);
            }
        }
    }
}