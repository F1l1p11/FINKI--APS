import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class firstSorting {

    static void oddEvenSort(int[] a, int n) {
        int[] odd = new int[n];
        int[] even = new int[n];
        int counterOdd = 0;
        int counterEven = 0;
        for (int i = 0 ;i < n; i++) {
            if (a[i] % 2 == 0) {
                even[counterEven] = a[i];
                counterEven++;
            } else {
                odd[counterOdd] = a[i];
                counterOdd++;
            }
        }
        for (int i = 0; i <counterEven; i++) {
            for (int j = i+1;j<counterEven;j++){
                if (even[i] < even[j]) {
                    int temp = even[i];
                    even[i] = even[j];
                    even[j] = temp;
                }
            }
        }
        for (int i = 0; i < counterOdd; i++) {
            for (int j = i+1;j<counterOdd;j++){
                if (odd[i] > odd[j]) {
                    int temp =  odd[i];
                    odd[i] = odd[j];
                    odd[j] = temp;
                }
            }
        }
        int mainCounter = 0;
        for (int i = 0; i < counterOdd; i++) {
            a[mainCounter] = odd[i];
            mainCounter++;
        }
        for (int i = 0; i < counterEven; i++) {
            a[mainCounter] = even[i];
            mainCounter++;
        }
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
        oddEvenSort(a,n);
        for(i=0;i<n-1;i++)
            System.out.print(a[i]+" ");
        System.out.print(a[i]);
    }
}