import java.util.Scanner;
import java.util.Arrays;

public class Something4 {

    public static int Calculate(int[] start, int[] end, int n) {
        Arrays.sort(start);
        Arrays.sort(end);

        int current = 1;
        int max = 1;
        int office = 1;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (end[i] >= start[j]) {
                    current++;
                }
            }
            if (current > max) {
                max = current;
                office = max;
            }
            current = 1;
        }
        return office;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] start = new int[n];
        int[] end = new int[n];

        for (int i = 0; i < n; i++) {
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();
        }

        System.out.println(Calculate(start, end, n));
    }
}
