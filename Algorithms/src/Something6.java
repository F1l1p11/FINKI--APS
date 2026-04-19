import java.util.Scanner;

public class Something6 {

    public static boolean Positive(String S) {
        int numberOnes = 0;
        int numberZeros = 0;
        for (int i = 0; i < S.length(); i++) {
            if (S.charAt(i) == '1') {
                numberOnes++;
            }
            if (S.charAt(i) == '0') {
                numberZeros++;
            }
        }
        return numberOnes > numberZeros;
    }

    public static void Calculate(String S) {
        int number = 0;
        for (int i = 0; i < S.length(); i++) {
            String temp = "";
            for (int j = i; j < S.length(); j++) {
                temp += S.charAt(j);
                if (Positive(temp)) {
                    number++;
                }
            }
        }
        System.out.println(number);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        String S = sc.nextLine();

        Calculate(S);
    }
}
