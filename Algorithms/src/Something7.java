import java.util.Scanner;

public class Something7 {

    public static void calc(int[] array, int n) {
        int[] tempArray = new int[n];
        long max = array[0];
        for (int i = 0; i < n; i++) {
            tempArray[i] = array[i];
            for (int j = 0; j < i; j++) {
                if (array[j] < array[i]) {
                    tempArray[i] = Math.max(tempArray[i], tempArray[j] * array[i]);
                }
            }
            max = Math.max(max, tempArray[i]);
        }
        for (int i = 0; i < n; i++) {
            System.out.print(tempArray[i] + " ");
        }
        System.out.println();
        System.out.println(max);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        calc(array, n);
    }
}