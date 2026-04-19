import java.util.Scanner;

public class labSomething {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        OBHT<String,OBHT<String,String>> hashMap = new OBHT<>(n*2);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            int index = hashMap.search(data[0]);
            if (index == -1) {
                OBHT<String,String> inner = new OBHT<>(20);
                inner.insert(data[1],"something");
                hashMap.insert(data[0],inner);
            } else {
                OBHT<String,String> inner = hashMap.getBucket(index).value;
                inner.insert(data[1],"something");
            }
        }

        int m =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            OBHT<String,String> inner = hashMap.getBucket(hashMap.search(data[0])).value;
            boolean flag = false;
            for (int j = 1; j < data.length; j++) {
                if (inner.search(data[j]) != -1) {
                    System.out.println("BLOCKED");
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                System.out.println("ALLOWED");
            }
        }
    }
}
