import java.util.Scanner;

public class fuckAround {
    static void something (int[] array, int n) {
        int [][] tempArray = new int[n][n];
        int current = 0;
        int max = 0;
        int index = 0;
        for (int i = 0; i < n; i++) {
            int counter = 0;
            for (int j = i; j < n; j++) {
                if (array[i] < array[j]) {
                    tempArray[i][j] = array[j];
                    counter++;
                }
            }
            if (counter > max) {
                max = counter;
                index = i;
                current = array[i];
            }
        }
        int[] something = new int[n];
        int ttt = 0;
        something[ttt] = current;
        ttt++;
        for (int i = 1; i < n; i++) {
            if (tempArray[index][i] > current) {
                something[ttt] = tempArray[index][i];
                current = tempArray[index][i];
                ttt++;
            }
        }

        for (int i = 0; i < ttt; i++) {
            System.out.print(something[i] + " ");
        }

    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        something(array, n);
    }
}
//6
//3 100 4 5 150 6