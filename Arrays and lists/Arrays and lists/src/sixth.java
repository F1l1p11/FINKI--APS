import java.util.Scanner;

public class sixth {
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
        SLLNode<String> node = null;
        while (temp != null) {
            if (temp.element.length() == m) {
                node = temp;
            }
            temp=temp.succ;
        }
        if (node != null) {
            array.insertFirst(node.element);
            array.delete(node);
        }
        System.out.println(array.toString());
    }
}
