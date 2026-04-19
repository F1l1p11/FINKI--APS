import java.util.LinkedList;
import java.util.Scanner;
import java.util.Queue;

public class third {
    static class person {
        String name;
        int requests;
        person(String name, int requests) {
            this.name = name;
            this.requests = requests;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Queue<person> q = new LinkedList<person>();

        for  (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String name = parts[0];
            int requests = Integer.parseInt(parts[1]);
            q.add(new person(name,requests));
        }

        while(!q.isEmpty()) {
            person current = q.poll();
            current.requests--;
            if (current.requests==0) {
                System.out.println(current.name);
            } else {
                q.add(current);
            }
        }
    }
}
