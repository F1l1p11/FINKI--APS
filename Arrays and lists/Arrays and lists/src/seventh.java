import java.util.Scanner;
public class seventh {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        DLL<Integer> array = new DLL<>();

        for (int i = 0; i < n; i++) {
            array.insertLast(input.nextInt());
        }
        int k = input.nextInt();
        System.out.println(array.toString());

        int shift = k % n;

        if (shift != 0) {
            for (int i = 0; i < shift; i++) {
                DLLNode<Integer> temp = array.getLast();
                array.insertFirst(temp.element);
                array.delete(temp);
            }
        }
        System.out.println(array.toString());
    }
}
