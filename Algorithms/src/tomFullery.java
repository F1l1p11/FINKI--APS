import java.util.Scanner;
public class tomFullery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array = new int[n];
        int[] dp = new int [n];
        int max = array[0];
        for (int i = 0; i < n; i++) {
            dp[i] = array[i];
            for (int j = 0; j < i; j++) {
                if (array[j] < array[i]) {
                    dp[i] = Math.max(dp[i], dp[j] * array[i]);
                }
            }
            max = Math.max(max, dp[i]);
        }
    }
}
