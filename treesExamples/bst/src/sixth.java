import java.util.Scanner;

public class sixth {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        sc.nextLine();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int i = 0; i < n+q; i++) {
            String line = sc.nextLine();
            String[] data =  line.split(" ");
            if (data[0].equals("insert")) {
                tree.insert(Integer.parseInt(data[1]));
            } else {
                BNode<Integer> node = tree.find(Integer.parseInt(data[1]));
                int number = tree.problemSixth(tree.getRoot(),node,1);
                System.out.println(number);
            }
        }
    }
}