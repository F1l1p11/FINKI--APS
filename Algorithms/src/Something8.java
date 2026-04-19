import java.util.Arrays;
import java.util.Scanner;

public class Something8 {
    public static int operationSubtract(int number) {
        int[] dp = new int[100001];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i < dp.length; i++) {
            dp[i] = i;
            for (int j = 1; j*j <= i; j++) {
                dp[i] = Math.min(dp[i-j*j]+1, dp[i]);
            }
        }
        return dp[number];
    }

    public static int mySolution(int number) {
        int smth = (int) Math.sqrt(number);
        System.out.println(smth);
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < smth; i++) {
            int temp = smth - i;
            System.out.println(temp);
            int tempNumber = number;
            int counter = 0;
            while (tempNumber > 0) {
                int power = (int) Math.pow(temp, 2);
                if (power <= tempNumber) {
                    System.out.println(tempNumber + " " + power);
                    tempNumber -= power;
                    counter++;
                } else {
                    temp--;
                }
            }
            System.out.println("-------------------------");
            if (counter < min) {
                min = counter;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int smth = input.nextInt();
        System.out.println(operationSubtract(smth));
        System.out.println(mySolution(smth));
    }
}

//1.
//curl http://185.153.49.149/lab/api/kmib/students
//curl -I http://185.153.49.149/lab/api/kmib/students
//wget -qO- http://185.153.49.149/lab/api/kmib/students
//wget --server-response -qO- http://185.153.49.149/lab/api/kmib/students
//        2.
//curl http://185.153.49.149/lab/api/kmib/students/filter?indexPrefix=24
//curl -I "http://185.153.49.149/lab/api/kmib/students/filter?indexPrefix=24"
//wget -qO- "http://185.153.49.149/lab/api/kmib/students/filter?indexPrefix=24"
//wget --server-response -qO- "http://185.153.49.149/lab/api/kmib/students/filter?indexPrefix=24"
//        3.
//curl -X POST http://185.153.49.149/lab/api/kmib/students/add -H "Content-Type: application/json" -d "{\"username\":\"241535\",\"name\":\"f\",\"surname\":\"t\"}"
//wget --method=POST --header="Content-Type: application/json" --body-data='{"username":"241535","name":"f","surname":"t"}' -qO- http://185.153.49.149/lab/api/kmib/students/add
//        4.
//curl http://185.153.49.149/lab/api/kmib/students/view/241535
//curl -I http://185.153.49.149/lab/api/kmib/students/view/241535
//wget -qO- http://185.153.49.149/lab/api/kmib/students/view/241535
//wget --server-response -qO- http://185.153.49.149/lab/api/kmib/students/view/241535
//        5.
//curl -X POST http://185.153.49.149/lab/api/kmib/login -H "Content-Type:application/x-www-form-urlencoded" -d "username=241535"
//        {"username":"241535","token":"EDrHTefXRX"}
//        6.
//curl http://185.153.49.149/lab/api/kmib/students/details/241535 -H "Authorization: Bearer EDrHTefXRX"
//wget --header="Authorization: Bearer EDrHTefXRX" -qO- http://185.153.49.149/lab/api/kmib/students/details/241535
//        7.
//curl -X PATCH "http://185.153.49.149/lab/api/kmib/students/modify?labGroupName=grupa14" -H "Authorization: Bearer EDrHTefXRX"
//wget --method=PATCH --header="Authorization: Bearer EDrHTefXRX" -qO- "http://185.153.49.149/lab/api/kmib/students/modify?labGroupName=grupa14"
//        8.
//curl -o keyfile.txt http://185.153.49.149/lab/api/kmib/key/download -H "Authorization: Bearer EDrHTefXRX"
//wget --header="Authorization: Bearer EDrHTefXRX" http://185.153.49.149/lab/api/kmib/key/download
//        9.
//curl -X POST http://185.153.49.149/lab/api/kmib/key/verify -H "Authorization: Bearer EDrHTefXRX" -F "file=@keyfile"