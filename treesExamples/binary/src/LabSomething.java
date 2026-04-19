import java.util.Scanner;

public class LabSomething {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BTree<Integer> tree = new BTree<>();
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            if (i == 0) {
                tree.makeRoot(Integer.parseInt(data[0]));
            } else {
                // paretn child kade
                BNode<Integer> node = tree.ffind(tree.root,Integer.parseInt(data[0]),null);
                int where = data[2].equals("LEFT") ? BNode.LEFT : BNode.RIGHT;
                tree.addChild(node,where,Integer.parseInt(data[1]));
            }
        }

        int result = tree.compute (tree.root);
        System.out.println(result);
    }
}
