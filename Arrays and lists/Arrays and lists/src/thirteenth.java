import java.util.Scanner;
public class thirteenth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DLL<Integer> array = new DLL<>();

        for (int i = 0; i < n; i++) {
            array.insertLast(sc.nextInt());

        }
        int counter = 0;
        DLLNode<Integer> temp = array.getFirst();
        for  (int i = 0; i < n; i++) {
            DLLNode<Integer> forward = temp.succ;
            DLLNode<Integer> backward = temp.pred;
            float averageForward = 0;
            float averageBackward = 0;
            int j = 0;
            int k = 0;
            while (forward != null) {
                averageForward +=  forward.element;
                forward=forward.succ;
                j++;
            }
            while (backward != null) {
                averageBackward +=  backward.element;
                backward=backward.pred;
                k++;
            }
            if ((averageForward/j) < (averageBackward/k)) {
                counter++;
            }
            temp = temp.succ;
        }
        System.out.println(counter);
    }
}
