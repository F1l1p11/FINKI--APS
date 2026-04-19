import java.util.LinkedList;
public class sixth {
    public static void main(String[] args) {
        DLL<DLL<Integer>> dll = new DLL<>();

        DLL<Integer> d1 = new DLL<>();
        d1.insertLast(1);
        d1.insertLast(2);
        d1.insertLast(3);
        dll.insertLast(d1);

        DLL<Integer> d2 = new DLL<>();
        d2.insertLast(4);
        d2.insertLast(5);
        d2.insertLast(6);
        dll.insertLast(d2);

        DLL<Integer> d3 = new DLL<>();
        d3.insertLast(7);
        d3.insertLast(8);
        d3.insertLast(9);
        dll.insertLast(d3);
        DLLNode<DLL<Integer>> outer = dll.getFirst();

        while (outer != null) {
            DLL<Integer> inner = outer.element;
            DLLNode<Integer> temp = inner.getFirst();
            while (temp != null) {
                System.out.print(temp.element + " ");
                temp = temp.succ;
            }
            System.out.println();
            outer = outer.succ;
        }
    }
}
