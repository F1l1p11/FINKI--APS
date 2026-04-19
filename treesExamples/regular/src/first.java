import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SLLTree<Integer> tree = new SLLTree<>();

        int n = sc.nextInt();
        int q =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n + q; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");

            if (data[0].equals("root")) {
                tree.makeRoot(Integer.parseInt(data[1]));
            } else if (data[0].equals("add")) {
                Tree.Node<Integer> parent = tree.find(tree.root(),Integer.parseInt(data[1]),null);
                tree.addChild(parent, Integer.parseInt(data[2]));
            } else {
                Tree.Node<Integer> parent = tree.find(tree.root(),Integer.parseInt(data[1]),null);
                int number = tree.firstProblem(parent);
                System.out.println(number);
            }
        }
    }
}