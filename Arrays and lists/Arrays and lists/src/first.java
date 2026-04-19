import java.util.Scanner;

public class first {

    public static float getAverage (int[] arr, int n) {
        float sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        return sum / n;
    }

    public static void transform (int [] array, int n) {
        float average = getAverage (array, n);
        printArray(array,n);
        for  (int i = 0; i < n; i++) {
            if (array[i] < average) {
                for (int j = i; j < n-1; j++) {
                    array[j] = array[j+1];
                }
                n--;
                i--;
            }
        }
        printArray(array,n);
    }

    public static void printArray (int[] array, int n) {
        System.out.print("{" + array[0]);
        for (int i = 1; i < n; i++) {
            System.out.print("," + array[i]);
        }
        System.out.println("}");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        int [] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        transform (arr, n);
    }
}