import java.util.Scanner;

public class Something3 {

    public static void sortByIndex(int[] time, int[] money, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                float ratio1 = money[i] / (float) time[i];
                float ratio2 = money[j] / (float) time[j];
                if (ratio1 < ratio2) {
                    int tempTime = time[i];
                    int tempMoney = money[i];
                    time[i] = time[j];
                    money[i] = money[j];
                    time[j] = tempTime;
                    money[j] = tempMoney;
                }
            }
        }
        float totalProfit = 0;
        int smth = 40;

        for (int i = 0; i < n; i++) {
            if (smth >= time[i]) {
                totalProfit += money[i];
                smth -= time[i];
            } else {
                float mon = money[i] / (float) time[i];
                totalProfit += mon * smth;
                break;
            }
        }
        System.out.println((int) totalProfit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] time = new int[n];
        int[] money = new int[n];
        for (int i = 0; i < n; i++) {
            time[i] = sc.nextInt();
            money[i] = sc.nextInt();
        }
        sortByIndex(time, money, n);
    }
}
