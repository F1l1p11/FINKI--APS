import java.util.Scanner;

public class second {
    public static void change (String [] array, int n) {
        for  (int i = 0; i < n; i++) {
            String temp = "";
            for (int j = array[i].length()-1; j >= 0; j--) {
                temp += array[i].charAt(j);
            }
            array[i] = temp;
        }

        for  (int i = 0; i < n; i++) {
            System.out.println(array[i]);
        }
    }

    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String [] array = new String[n];
        for (int i =0;i<n;i++) {
            array[i] = sc.next();
        }
        change (array, n);
    }
}
