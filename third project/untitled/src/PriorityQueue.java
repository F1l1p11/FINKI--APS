import java.util.NoSuchElementException;

public class PriorityQueue<E extends Comparable<E>> implements Queue<E> {

    SLLNode<E> front, rear;
    int length;

    public PriorityQueue() {
        clear();
    }

    public boolean isEmpty() {
        return (length == 0);
    }

    public int size() {
        return length;
    }

    public E peek() {
        if (front == null)
            throw new NoSuchElementException();
        return front.element;
    }

    public void clear() {
        front = rear = null;
        length = 0;
    }

    public void enqueue(E x) {
        SLLNode<E> latest = new SLLNode<E>(x, null);
        SLLNode<E> previous = front;
        if (isEmpty()) {
            front = rear = latest;
        } else if (latest.element.compareTo(front.element) < 0) {
            latest.succ = front;
            front = latest;
        } else {
            boolean is_latest_max=true;
            while(previous.succ !=null){
                if (latest.element.compareTo(previous.succ.element) < 0) {
                    latest.succ = previous.succ;
                    previous.succ = latest;
                    is_latest_max = false;
                    break;
                }
                else{
                    previous = previous.succ;
                }
            }
            if (is_latest_max){
                rear.succ = latest;
                rear = latest;
            }
        }
        length++;
    }

    public E dequeue() {

        if (front != null) {
            E frontmost = front.element;
            front = front.succ;
            if (front == null) rear = null;
            length--;
            return frontmost;
        } else
            throw new NoSuchElementException();
    }

    public String toString() {
        SLLNode<E> current = front;
        StringBuilder s = new StringBuilder();
        while (current != null) {
            s.append(current.element);
            s.append(" ");
            current = current.succ;
        }
        return s.toString();
    }
    public static void main(String[] args) {
        PriorityQueue<Integer> q=new PriorityQueue<>();
        q.enqueue(6);
        System.out.println("tekovna sostojba:"+q+" prv za vadenje:"+q.peek());
        q.enqueue(9);
        System.out.println("tekovna sostojba:"+q+" prv za vadenje:"+q.peek());
        q.enqueue(4);
        System.out.println("tekovna sostojba:"+q+" prv za vadenje:"+q.peek());
        q.enqueue(7);
        System.out.println("tekovna sostojba:"+q+" prv za vadenje:"+q.peek());
    }
}
