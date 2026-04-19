import java.util.NoSuchElementException;
import java.util.Scanner;

class SortedQueue {
    static ArrayQueue<Integer> q =
            new ArrayQueue<Integer>(1000);

    static boolean checkSorted(int n) {

        LinkedStack<Integer> st = new LinkedStack<Integer>();

        int expected = 1;
        int fnt;

        while (q.size() != 0) {
            fnt = q.peek();
            q.dequeue();

            if (fnt == expected)
                expected++;

            else {

                if (st.size() == 0) {
                    st.push(fnt);
                } else if (st.size() != 0 && st.peek() < fnt) {
                    return false;
                } else
                    st.push(fnt);
            }

            while (st.size() != 0 &&
                    st.peek() == expected) {
                st.pop();
                expected++;
            }
        }

        if (st.size() == 0)
            return true;

        return false;
    }

    static boolean isSorted(int n) {

        LinkedStack<Integer> st = new LinkedStack<Integer>();

        if (q.size() == 0) return true;
        int current = q.dequeue();
        int fnt;

        while (q.size() != 0) {
            fnt = q.dequeue();
            if (fnt <= current) return false;
        }
        return true;
    }

    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        for (int i = 0; i < n; i++)
            q.enqueue(s.nextInt());

        if (isSorted(n))
            System.out.print("Da");
        else
            System.out.print("Ne");
    }
}

