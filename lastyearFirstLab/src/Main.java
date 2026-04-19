//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        SLL<String> array = new SLL<>();
//
//        int n = sc.nextInt();
//        for (int i = 0; i < n; i++) {
//            array.insertLast(sc.next());
//        }
//
//        int m = sc.nextInt();
//
//
//
//        array.print();
//
//        array.transformSLL(m);
//
//        array.print();
//    }
//}
import java.util.Scanner;

public class Main
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of nodes: ");
        int n = sc.nextInt();
        SLL array =  new SLL();
        for  (int i = 0; i < n; i++)
        {
            String smth;
            smth = sc.next();
            array.insertLast(smth);
        }

        System.out.println("Enter a number: ");
        int m = sc.nextInt();

        System.out.println("-------------------------------");
        System.out.println("Before transform: ");
        System.out.println(array.printSLL());

        array.changeSLL(m);

        System.out.println("After transform: ");
        System.out.println(array.printSLL());
    }
}