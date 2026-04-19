import java.util.Scanner;

public class fourth {

    private static int najdolgaOpagackaSekvenca(int[] a) {
        int [] tempArray = new int[a.length];

        int result = 0;
        for (int i = 0; i < tempArray.length; i++) {
            int max = 0;
            for (int j = 0; j < i; j++) {
                if(a[j] > a[i]) {
                    max = Math.max(max, tempArray[j]);
                }
            }
            tempArray[i] = max + 1;
            result = Math.max(result, tempArray[i]);
        }

        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int [] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        System.out.println(najdolgaOpagackaSekvenca(array));
    }
}
