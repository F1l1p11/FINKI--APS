import java.util.NoSuchElementException;

public class LinkedStack <E> implements Stack<E> {
    private SLLNode<E> top;
    int size;

    public LinkedStack() {
        top = null;
        size = 0;
    }

    public boolean isEmpty() {
        return (top == null);
    }

    public E peek() {
        if (top == null) {
            throw new NoSuchElementException();
        } return top.element;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    public void push(E x) {
        top = new SLLNode<E>(x,top);
        size++;
    }

    public int size() {
        return size;
    }

    public E pop() {
        if (top == null) {
            throw new NoSuchElementException();
        }
        E topElem = top.element;
        top = top.succ;
        return topElem;
    }
}
