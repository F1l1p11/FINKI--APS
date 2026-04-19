import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class labSomethingSomething {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        OBHT<String,Set<String>> hashMap = new OBHT<>(n*2);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            int index = hashMap.search(data[0]);
            if (index == -1) {
                Set<String> set = new HashSet<>();
                set.add(data[1]);
                hashMap.insert(data[0],set);
            } else {
                Set<String> inner = hashMap.getBucket(index).value;
                inner.add(data[1]);
            }
        }

        int m =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split(" ");
            Set<String> inner = hashMap.getBucket(hashMap.search(data[0])).value;
            boolean flag = false;
            for (int j = 1; j < data.length; j++) {
                if (inner.contains(data[j])) {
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
