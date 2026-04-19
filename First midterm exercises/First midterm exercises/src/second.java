import java.util.Scanner;

public class second {

    public static long findMagicNumber(DLL<DLL<Integer>> list) {
        DLLNode<DLL<Integer>> outerNode = list.getFirst();
        long result = 1;
        for (int i = 0; i < list.length(); i++) {
            int sum = 0;
            DLL<Integer>innerArray = outerNode.element;
            DLLNode<Integer> innerNode = innerArray.getFirst();
            for  (int j = 0; j < innerArray.length(); j++) {
                sum += innerNode.element;
                innerNode=innerNode.succ;
            }
            result *= sum;
            outerNode=outerNode.succ;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        DLL<DLL<Integer>> array = new DLL<DLL<Integer>>();
        for (int i = 0; i < n; i++) {
            DLL<Integer> tmp = new DLL<Integer>();
            for (int j = 0; j < m; j++) {
                tmp.insertLast(in.nextInt());
            }
            array.insertLast(tmp);
        }
        in.close();
        System.out.println(findMagicNumber(array));
    }

}