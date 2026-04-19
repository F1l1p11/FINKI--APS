import java.util.Scanner;
import java.util.Arrays;

public class Something5 {
    public static void Calculate(int[] array, int n, int m) {
        Arrays.sort(array);
        int current = 0;
        int min = 0;
        int i = 0;
        int element = array[0];
        while (current < m) {
            while (i < n && array[i] - 2 <= current + 1) {
                element = array[i];
                i++;
            }
            min++;
            current = element + 2;
        }
        System.out.println(min);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        Calculate(array, n, m);
    }
}
