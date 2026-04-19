import java.util.Scanner;

public class testSomething {

    static void print (int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print (array[i] + " ");
        }
    }

    static void bubbleSort (int[] array) {
        for (int i = 0 ; i < array.length; i++) {
            for (int j = i + 1; j < array.length - 1; j++) {
                if (array[j] < array [i]) {
                    int temp = array[j];
                    array[j] = array[i];
                    array[i] = temp;
                }
            }
        }

        print (array);
    }

    static void insertionSort (int[] array) {
        for (int i = 0; i < array.length; i++) {
            int min = array[i];
            int indexMin = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < min) {
                    min = array[j];
                    indexMin = j;
                }
            }
            array[indexMin] = array[i];
            array[i] = min;
        }
        print (array);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n =  sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        insertionSort(array);
    }
}
