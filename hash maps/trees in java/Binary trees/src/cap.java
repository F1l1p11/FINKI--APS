import java.util.Scanner;
public class cap {

    static BNode<Integer> something (BNode<Integer> node, int value, BNode<Integer> correct) {
        if (node == null) {
            return correct;
        }

        if (node.info ==  value) {
            correct = node;
        }

        correct = something(node.left,value,correct);
        correct = something(node.right,value,correct);

        return correct;
    }
    static int max = 0;
    static int something1 (BNode<Integer> node) {
        if (node == null) {
            return 0;
        }

        int leftSum = something1(node.left);
        int rightSum = something1(node.right);

        int currentSum = leftSum + rightSum;

        if (node.left != null && node.right != null) {
            currentSum += node.info;
        }

        max = Math.max(currentSum, max);
        return currentSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BTree<Integer> tree = new BTree<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                int temp = sc.nextInt();
                tree.makeRoot(temp);
                sc.nextLine();
            } else {
                String input = sc.nextLine();
                String[] data = input.split(" ");
                int parent = Integer.parseInt(data[0]);
                int kid =  Integer.parseInt(data[1]);
                String side = data[2];
                int where = side.equals("LEFT") ? BNode.LEFT:BNode.RIGHT;
                BNode<Integer> parentNode = something(tree.root,parent,null);
                tree.addChild(parentNode,where,kid);
            }
        }
        something1(tree.root);
        System.out.println(max);
    }
}
