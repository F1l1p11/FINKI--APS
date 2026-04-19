import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m  = sc.nextInt();
        sc.nextLine();

        OBHT<String,BNode<String>> map = new OBHT<>((m+n)*2);
        BTree<String> tree = new BTree<>();

        for (int i = 0; i < n+m; i++) {
            String input = sc.nextLine();
            String[] data =  input.split(" ");
            String cmd = data[0];

            if (cmd.equals("root")) {
                tree.makeRoot(data[1]);
                map.insert(data[1],tree.root);
            }

            else if (cmd.equals("add")) {
                String parentName = data[1];
                String childName = data[2];
                String side =  data[3];

                int where = side.equals("LEFT") ? BNode.LEFT : BNode.RIGHT;

                int index = map.search(parentName);
                BNode<String> parentNode = map.getBucket(index).value;

                BNode<String> childNode = tree.addChild(parentNode,where,childName);

                map.insert(childName,childNode);
            }

            else if (cmd.equals("ask")) {
                String nodeName = data[1];
                int index =  map.search(nodeName);

                BNode<String> node = map.getBucket(index).value;

                System.out.println(tree.subtreeDegreeSum(node));
                System.out.println(tree.problemFifth(node));
            }
        }
    }
}
