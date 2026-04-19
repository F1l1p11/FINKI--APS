import java.util.Scanner;

public class fifth {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        input.nextLine();
        SLL<String> array = new SLL<>();
        for (int i = 0; i < n; i++) {
            String temp = input.nextLine();
            array.insertLast(temp);
        }
        int m = input.nextInt();

        System.out.println(array.toString());

        SLLNode<String> temp = array.getFirst();

        int size = array.size();

        int i = 0;

        while (temp.succ != null && size > i) {
            SLLNode<String> next = temp.succ;
            if (temp.element.length() == m) {
                array.insertLast(temp.element);
                array.delete(temp);
            }
            temp=next;
            i++;
        }
        System.out.println(array.toString());
    }
}
