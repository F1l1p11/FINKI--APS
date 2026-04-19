import java.util.Scanner;
import java.util.Arrays;

public class Something2 {

    public static int calculate(int[] arrive, int[] depart, int n) {
        Arrays.sort(arrive);
        Arrays.sort(depart);
        int current = 1;
        int platforms = 1;
        int max = 1;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (depart[i] >= arrive[j]) {
                    current++;
                }
            }
            if (current > max) {
                max = current;
                platforms = current;
            }
            current = 1;
        }
        return platforms;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arrive = new int[n];
        int[] depart = new int[n];

        for (int i = 0; i < n; i++) {
            arrive[i] = sc.nextInt();
            depart[i] = sc.nextInt();
        }

        System.out.println(calculate(arrive, depart, n));
    }
}
