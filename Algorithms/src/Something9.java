import java.util.Scanner;
import java.util.Arrays;

public class Something9 {
    public static int Calculate(int[] array, int n, int m) {
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (array[mid] == m) {
                return mid;
            } else if (array[mid] < m) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        int result = Calculate(array, n, m);
        if (result == -1) {
            System.out.println("Ne postoi");
        } else {
            System.out.println(result);
        }
    }
}
