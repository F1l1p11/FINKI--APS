import java.util.Scanner;
public class twelfth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DLL<Integer> array = new DLL<>();

        for (int i = 0; i < n; i++) {
            array.insertLast(sc.nextInt());
        }

        int k = sc.nextInt();
        System.out.println(array.toString());
        for  (int i = 0; i < k; i++) {
            DLLNode<Integer> temp = array.getFirst();
            array.insertLast(temp.element);
            array.deleteFirst();
        }

        System.out.println(array.toString());
    }
}
