import java.util.Scanner;
public class tenth {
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
                if (temp.succ != null) {
                    array.insertAfter(k,temp.succ);
                    array.delete(temp);
                    temp = temp.succ.succ;
                } else {
                    array.insertFirst(k);
                    array.delete(temp);
                    temp = array.getFirst();
                }
            }
        }
        System.out.println(array.toString());
    }
}
