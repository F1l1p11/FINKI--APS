import java.util.Scanner;

public class testLabFromHome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        OBHT<String,Integer> table = new OBHT<>(n*2);
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String input = sc.nextLine();
            String[] data = input.split("\\.");
            String ip = data[0] + "." + data[1] + "." + data[2];
            int  node = table.search(ip);
            if (node == -1) {
                table.insert(ip,1);
            } else {
                int count = table.getBucket(node).value;
                table.insert(ip,count+1);
            }
        }

        int m = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String input = sc.nextLine();
            String[] data = input.split("\\.");
            String ip = data[0] + "." + data[1] + "." + data[2];

            int node =  table.search(ip);
            if (node == -1) {
                System.out.println(0);
            } else {
                System.out.println(table.getBucket(node).value);
            }
        }
    }
}
