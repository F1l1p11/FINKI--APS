import java.util.Scanner;

public class Lab2 {

    public static void transform (DLL<Integer> array, int m, int k) {
        DLLNode<Integer> temp = array.find(m);
        if (temp == null) {
            return;
        }
        boolean smth = true;
        DLLNode<Integer> tmp = temp;
        for (int i = 0; i < k; i++) {
            if (tmp.pred == null) {
                tmp = array.getLast();
                smth=false;
            } else {
                tmp = tmp.pred;
                smth=true;
            }
        }
        if (smth) {
            array.insertBefore(m,tmp);
        } else {
            array.insertAfter(m,tmp);
        }
        array.delete(temp);
    }

    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        DLL<Integer> array = new DLL<Integer>();
        for (int i=0;i<n;i++) {
            array.insertLast(sc.nextInt());
        }

        int m =  sc.nextInt();

        int k = sc.nextInt();

        System.out.println(array.toString());

        transform(array,m,k);

        System.out.println(array.toString());
    }
}