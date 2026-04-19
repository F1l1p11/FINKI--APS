import java.util.Scanner;
public class ninth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DLL<Integer> array = new DLL<>();

        for (int i = 0; i < n; i++) {
            array.insertLast(sc.nextInt());
        }

        int k = sc.nextInt();
        int m = sc.nextInt();

        int shift = m % n;
        System.out.println(array.toString());
        DLLNode<Integer> temp = array.find(k);
        if (temp != null) {
            for (int i = 0; i < shift; i++) {
                if (temp.pred != null) {
                    array.insertBefore(k,temp.pred);
                    array.delete(temp);
                    temp = temp.pred.pred;
                } else {
                    array.insertLast(k);
                    array.delete(temp);
                    temp = array.getLast();
                }
            }
        }
        System.out.println(array.toString());
    }
}
