import java.util.Scanner;

public class first {

    public static void change(SLL<Integer> list, int br) {
        int counter = 0;
        SLLNode<Integer> temp = list.getFirst();
        SLLNode<Integer> element = null;
        for (int i = 0; i < list.length(); i++) {
            if (counter == 0 && temp.element == br) {
                element = temp;
                counter++;
            } else if (temp.element == br) {
                counter++;
            }
            temp=temp.succ;
        }
        if (counter % 2 != 0) {
            list.insertBefore(br,element);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        SLL<Integer> array = new SLL<>();

        for (int i = 0; i < n; i++) {
            array.insertLast(input.nextInt());
        }

        int m =  input.nextInt();

        change(array,m);
        System.out.println(array.toString());
    }
}
