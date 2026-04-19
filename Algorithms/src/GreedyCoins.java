import java.util.Scanner;

public class GreedyCoins {
    void sortCoins (int [] array, int n) {
        for (int i=0; i<n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (array[i] < array[j])
                {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    int greedyCoins(int [] array, int n, int m) {
        int result = 0;
        for (int i=0; i<n; i++) {
            int coin = array[i];
            int diff = m / coin;
            m = m - (diff * coin);
            result+=diff;
        }
        return result;
    }

    public static void main (String [] args){
        int [] coins = new int [5];
        coins[0] = 1;
        coins[1] = 2;
        coins[2] = 5;
        coins[3] = 10;
        coins[4] = 50;

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();

        GreedyCoins g = new GreedyCoins();

        g.sortCoins(coins, 5);

        System.out.println("The smallest number of coins is: " + g.greedyCoins(coins,5,m));
    }
}