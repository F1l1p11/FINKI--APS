import java.util.Scanner;
public class third {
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

        while (temp != null) {
            if (temp.element.length() == m) {
                array.insertAfter("Target",temp);
                temp=temp.succ;
            }
            temp=temp.succ;
        }
        System.out.println(array.toString());
    }
}