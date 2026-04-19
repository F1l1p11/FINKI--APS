import java.io.*;
import java.util.*;


public class ArrayQueue<E> {
    E[] elems;
    int length, front, rear;


    @SuppressWarnings("unchecked")
    public ArrayQueue (int maxLength) {
        elems = (E[]) new Object[maxLength];
        clear();
    }

    public boolean isEmpty() {
        return (length == 0);
    }

    public int size() {
        return length;
    }

    public void clear() {
        length = 0;
        front = rear = 0;
    }

    public E peek() {
        if (length > 0) {
            return elems[front];
        } else {
            throw new NoSuchElementException();
        }
    }

    public void enqueue(E x) {
        if (length == elems.length) {
            throw new NoSuchElementException();
        }
        elems[rear++] = x;
        if (rear == elems.length) {
            rear = 0;
        }
        length++;
    }

    public E dequeue() {
        if (length > 0) {
            E frontmost = elems[front];
            elems[front++] = null;
            if (front == elems.length) {
                front = 0;
            }
            length--;
            return frontmost;
        } else {
            throw new NoSuchElementException();
        }
    }
}
