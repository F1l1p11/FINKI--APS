//public class SLLNode<E> {
//    protected E element;
//    protected SLLNode<E> successor;
//
//    public SLLNode (E element, SLLNode<E> successor)
//    {
//        this.element = element;
//        this.successor = successor;
//    }
//}
public class SLLNode <E> {
    protected E element;
    protected SLLNode <E> successor;

    public SLLNode (E element, SLLNode <E> successor) {
        this.element = element;
        this.successor = successor;
    }
}