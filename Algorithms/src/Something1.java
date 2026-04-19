import java.util.Scanner;

public class Something1 {
    public static void sort(int[] array, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (array[i] < array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    public static String transform(int[] array, int n) {
        String biggest = "";
        for (int i = 0; i < n; i++) {
            biggest += array[i];
        }
        return biggest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        sort(array, n);
        String biggest = transform(array, n);
        System.out.println(biggest);
    }
}
