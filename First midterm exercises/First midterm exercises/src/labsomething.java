import java.util.Scanner;
public class labsomething {
    public static void calculate (int [] array, int n) {
        long max = 0;
        for (int i = 0; i < n; i++) {
            int current = array[i];
            for (int j = i ; j < n; j++) {
                long temp = array[i];
                for (int k = j; k < n; k++) {
                    if (current < array[k]) {
                        temp *= array[k];
                        current = array[k];
                    }
                }
                if (temp > max) {
                    max = temp;
                }
            }
        }
        System.out.println(max);
    }

    public static void calc (int [] array, int n) {
        int [] tempArray =  new int[n];
        long max = array[0];
        for (int i = 0; i < n; i++) {
            tempArray[i] = array[i];
            for (int j = 0; j < i; j++) {
                if (array[j] < array[i]) {
                    tempArray[i] = Math.max(tempArray[i], tempArray[j] * array[i]);
                }
            }
            max =  Math.max(max, tempArray[i]);
        }
        System.out.println(max);
    }

    //6
    //3 100 4 5 150 6
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        calc(array, n);
    }
}
