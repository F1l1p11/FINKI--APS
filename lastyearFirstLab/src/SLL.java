//public class SLL<E> {
//    private SLLNode<E> first;
//
//    public SLL ()
//    {
//        this.first = null;
//    }
//
//    public void insertFirst (E element)
//    {
//        SLLNode<E> insert = new SLLNode<E> (element,null);
//        insert.successor = first;
//        first =  insert;
//    }
//
//    public void insertLast (E element)
//    {
//        if (first != null)
//        {
//            SLLNode<E> temp = first;
//            while (temp.successor != null)
//            {
//                temp = temp.successor;
//            }
//            temp.successor = new SLLNode<E> (element,null);
//        }
//        else {
//            insertFirst(element);
//        }
//    }
//
//    public void insertAfter (E element, SLLNode<E> node)
//    {
//        if (node != null) {
//            SLLNode<E> ins = new SLLNode<E>(element, node.successor);
//            node.successor = ins;
//        } else {
//            System.out.println("Dadeniot jazol e null");
//        }
//    }
//
//    public void print ()
//    {
//        if (first != null)
//        {
//            SLLNode<E> temp = first;
//            System.out.print(first.element);
//            while  (temp.successor != null)
//            {
//                temp = temp.successor;
//                System.out.print("->" + temp.element);
//            }
//            System.out.println();
//        }
//        else {
//            System.out.println ("Empty array");
//        }
//    }
//
//    public void transformSLL (int m)
//    {
//        if (first != null)
//        {
//            SLLNode<E> temp = first;
//            String tempString = temp.element.toString();
//            if (tempString.length() == m)
//            {
//                insertAfter ( (E)"Target", temp);
//            }
//            while  (temp.successor != null)
//            {
//                temp = temp.successor;
//                tempString = temp.element.toString();
//                if (tempString.length() == m)
//                {
//                    insertAfter ( (E)"Target", temp);
//                }
//            }
//        }
//        else {
//            System.out.println("Empty array");
//        }
//    }
//
//}

public class SLL <E> {
    private SLLNode <E> first;

    public SLL ()
    {
        first = null;
    }

    public void insertFirst (E element)
    {
        SLLNode <E> insert = new SLLNode <E> (element, null);
        insert.successor = first;
        first =  insert;
    }

    public void insertLast (E element)
    {
        if (first == null)
        {
            insertFirst (element);
        }
        else {
            SLLNode <E> temporary = first;
            while (temporary.successor != null)
            {
                temporary = temporary.successor;
            }
            temporary.successor= new SLLNode<E> (element, null);
        }
    }

    public String printSLL ()
    {
        String array = "";
        SLLNode <E> temporary = first;
        while (temporary.successor != null)
        {
            array = array + temporary.element;
            array = array + "->";
            temporary = temporary.successor;
        }
        array = array + temporary.element;
        return array;
    }

    public void insertAfter (E element, SLLNode <E> node)
    {
            SLLNode<E> insert = new SLLNode<E>(element, node.successor);
            node.successor = insert;
    }

    public void changeSLL (int  m)
    {
        SLLNode<E> temp = first;
        while (temp.successor != null)
        {
            String smth = (String) temp.element;
            if (smth.length() == m)
            {
                insertAfter((E)"Target",temp);
            }
            temp = temp.successor;
        }
        String smth = (String) temp.element;
        if (smth.length() == m)
        {
            insertAfter((E)"Target",temp);
        }
    }
}