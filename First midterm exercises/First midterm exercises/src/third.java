import java.io.BufferedReader;
import java.io.InputStreamReader;

public class third {
    public  static void main(String[] args) throws Exception {
        int i,j,k;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); //adults
        int M = Integer.parseInt(br.readLine()); //kids

        br.close();

        if (N >= M) {
            System.out.println(N*100);
        } else {
            System.out.println(((M+N) - N)*100);
        }
        if (M == 0) {
            System.out.println ((N)*100);
        } else {
            System.out.println ((N+M-1)*100);
        }
    }
}
