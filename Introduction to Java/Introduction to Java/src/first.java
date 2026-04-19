import java.util.Scanner;

public class first {

    public static void transform (int [] array, int n) {
        int position = 0;
        for (int i = 0; i < n; i++) {
            if (array[i] == 0) {
                for (int j = i; j > position; j--) {
                    array[j] = array[j-1];
                }
                array[position]=0;
                position++;
            }
        }
        System.out.println("Transformiranata niza e:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n =  sc.nextInt();

        int [] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        transform(array, n);
    }
}