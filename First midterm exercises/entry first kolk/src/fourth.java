import java.util.Scanner;
public class fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int count_w = 0;
        int count_wo = 0;
        int count_wow = 0;

        for (char c : s.toCharArray()) {
            if (c == 'w') {
                count_w++;              // нова 'w'
                count_wow += count_wo;  // 'wo' + 'w' → 'wow'
            } else if (c == 'o') {
                count_wo += count_w;    // 'w' + 'o' → 'wo'
            }
        }

        System.out.println(count_wow);
    }
}
