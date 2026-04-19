import java.util.Scanner;

public class Lab1 {

    public static void transformDLL (DLL<Integer> array,int m)
    {
        for (int i=0; i<m; i++)
        {
            array.insertBefore (array.getLast().element,array.getFirst());
            array.deleteLast();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        DLL<Integer> array = new DLL<>();

        for (int i=0; i<n; i++)
        {
            array.insertLast(sc.nextInt());
        }

        int m = sc.nextInt();

        System.out.println(array.toString());

        transformDLL(array,m);

        System.out.println(array.toString());
    }
}