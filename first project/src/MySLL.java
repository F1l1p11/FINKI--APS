public class MySLL<E> {
    private SLLNode<E> first;

    MySLL() {
        this.first = null;
    }

    public void insertFirst(E o) {
        SLLNode<E> insert = new SLLNode<E>(o, null);
        insert.succ = first;
        first = insert;
    }

    public void insertAfter(E o, SLLNode<E> node) {
        if (node != null) {
            SLLNode<E> insert = new SLLNode<E>(o, node.succ);
            node.succ = insert;
        } else {
            System.out.println("The given node is empty");
        }
    }

    public void insertBefore(E o, SLLNode<E> node) {
        if (node != null) {
            if (node == first) {
                insertFirst(o);
                return;
            }
            SLLNode<E> temp = first;
            while (temp.succ != null && temp.succ != node) {
                temp = temp.succ;
            }
            if (temp.succ == node) {
                temp.succ = new SLLNode<E>(o, node);
            } else {
                System.out.println("The given node doesn't exist in the SLL");
            }
        } else {
            System.out.println("The given node is empty");
        }
    }

    public E deleteFirst() {
        if (first != null) {
            SLLNode<E> tmp = first;
            first = first.succ;
            return tmp.element;
        } else {
            System.out.println("The given node is empty");
            return null;
        }
    }

    public E delete(SLLNode<E> node) {
        if (node != null) {
            if (node == first) {
                return this.deleteFirst();
            }
            SLLNode<E> tmp = first;
            while (tmp.succ != null && tmp.succ != node) {
                tmp = tmp.succ;
            }
            if (tmp.succ == node) {
                tmp.succ = tmp.succ.succ;
                return node.element;
            } else {
                System.out.println("The given node doesn't exist in the SLL");
                return null;
            }
        } else {
            System.out.println("The given node is empty");
            return null;
        }
    }

    public SLLNode<E> getFirst(){
        return first;
    }

    public int size() {
        int size = 0;
        SLLNode<E> temp = first;
        while (temp != null) {
            size++;
            temp = temp.succ;
        }
        return size;
    }

    public void insertLast(E o) {
        if (first != null) {
            SLLNode<E> tmp = first;
            while (tmp.succ != null) {
                tmp = tmp.succ;
            }
            tmp.succ = new SLLNode<E> (o,null);
        } else {
            insertFirst(o);
        }
    }

    public SLLNode<E> find(E o) {
        if (first != null) {
            SLLNode<E> tmp = first;
            while (tmp.succ != null && tmp.element != o) {
                tmp=tmp.succ;
            }
            if (tmp.element.equals(o)) {
                return tmp;
            } else {
                System.out.println("The given element doesn't exist in the SLL");
                return null;
            }
        } else {
            System.out.println("SLL is empty");
            return null;
        }
    }

    public void merge(SLL<E> in) {
        if (first != null)
        {
            SLLNode<E> tmp = first;
            while (tmp.succ != null) {
                tmp = tmp.succ;
            }
            tmp.succ = in.getFirst();
        } else {
            first = in.getFirst();
        }
    }

    @Override
    public String toString() {
        String ret = new String();
        if (first != null) {
            SLLNode<E> tmp = first;
            ret += tmp.element;
            while (tmp.succ != null) {
                tmp = tmp.succ;
                ret += "->" + tmp.element;
            }
        } else
            ret = "Prazna lista!!!";
        return ret;
    }

    public void myMirror () {
        if (first != null) {
            SLLNode<E> one = first;
            SLLNode<E> two = null;
            SLLNode<E> three ;
            while (one != null) {
                three = one.succ;
                one.succ = two;
                two = one;
                one = three;
            }
            first = two;
        } else {
            System.out.println("SLL is empty");
        }
    }

}
