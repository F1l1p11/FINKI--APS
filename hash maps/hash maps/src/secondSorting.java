import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class secondSorting {

    static void shakerSort(int[] a, int n) {

        for (int i = 0; i < n / 2; i++) {

            // ---- FIND MIN FROM i TO n-1 ----
            int min = a[i];
            int indexMin = i;

            for (int m = i + 1; m < n - i; m++) {
                if (a[m] < min) {
                    indexMin = m;
                    min = a[m];
                }
            }

            // SHIFT RIGHT TO PLACE MIN AT POSITION i
            for (int j = indexMin; j > i; j--) {
                a[j] = a[j - 1];
            }
            a[i] = min;

            // PRINT AFTER FIRST PASS
            printArray(a, n);

            // ---- FIND MAX FROM i TO n-1-i ----
            int max = a[n - 1 - i];
            int indexMax = n - 1 - i;

            for (int ma = i; ma < n - i; ma++) {
                if (a[ma] > max) {
                    max = a[ma];
                    indexMax = ma;
                }
            }

            // SHIFT LEFT TO PLACE MAX AT POSITION n-1-i
            for (int j = indexMax; j < n - 1 - i; j++) {
                a[j] = a[j + 1];
            }
            a[n - 1 - i] = max;

            // PRINT AFTER SECOND PASS
            printArray(a, n);
        }
    }

    static void printArray(int[] a, int n) {
        for (int j = 0; j < n; j++) {
            System.out.print(a[j] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException{
        int i;
        BufferedReader stdin = new BufferedReader( new InputStreamReader(System.in));
        String s = stdin.readLine();
        int n = Integer.parseInt(s);

        s = stdin.readLine();
        String [] pom = s.split(" ");
        int [] a = new int[n];
        for(i=0;i<n;i++)
            a[i]=Integer.parseInt(pom[i]);
        shakerSort(a,n);
    }
}