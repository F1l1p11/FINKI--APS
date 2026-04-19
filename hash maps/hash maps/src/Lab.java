import java.util.Scanner;
public class Lab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        CBHT <String, Integer> table = new CBHT <> (2*n+1);
        sc.nextLine();
        for  (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            String[] temp = s.split("\\.");
            String network = temp[0] + "." + temp[1] + "." + temp[2];
            SLLNode<MapEntry<String,Integer>> found = table.search(network);
            if (found == null) {
                table.insert (network, 1);
            } else {
                int count = found.element.value;
                table.insert(network, count + 1);
            }
        }
        int M = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < M; i++) {
            String s = sc.nextLine();
            String[] temp = s.split("\\.");
            String network = temp[0] + "." + temp[1] + "." + temp[2];
            SLLNode<MapEntry<String, Integer>> found = table.search(network);

            if (found == null) {
                System.out.println(0);
            }
            else {
                System.out.println(found.element.value);
            }
        }
    }
}
