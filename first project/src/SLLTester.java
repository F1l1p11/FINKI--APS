public class SLLTester {
    public static void main(String[] args) {
        SLL<Integer> lista = new SLL<Integer>();
        lista.insertLast(5);
        System.out.println("Listata po vmetnuvanje na 5 kako posleden element: ");
        System.out.println(lista.toString());
        lista.print();

        lista.insertFirst(3);
        System.out.println("Listata po vmetnuvanje na 3 kako prv element: ");
        System.out.println(lista.toString());
        lista.print();

        lista.insertLast(1);
        System.out.println("Listata po vmetnuvanje na 1 kako posleden element: ");
        System.out.println(lista.toString());
        lista.print();

        lista.deleteFirst();
        System.out.println("Listata po brishenje na prviot element: ");
        System.out.println(lista.toString());
        lista.print();

        SLLNode<Integer> pom = lista.find(5);
        lista.insertBefore(2, pom);
        System.out.println("Listata po vmetnuvanje na elementot 2 pred elementot 5: ");
        System.out.println(lista.toString());
        lista.print();

        pom = lista.find(1);
        lista.insertAfter(3, pom);
        System.out.println("Listata po vmetnuvanje na elementot 3 posle elementot 1: ");
        System.out.println(lista.toString());
        lista.print();

        System.out.println("Momentalna dolzina na listata: " + lista.size());

        System.out.println("Listata po prevrtuvanje: ");
        lista.mirror();
        System.out.println(lista.toString());
        lista.print();

        pom = lista.find(2);
        lista.delete(pom);
        System.out.println("Listata po brishenje na elementot 2: ");
        System.out.println(lista.toString());
        lista.print();

        System.out.println("Momentalna dolzina na listata: " + lista.size());

        lista.deleteList();
        System.out.println("Pecatenje na listata po nejzino brishenje: ");
        System.out.println(lista.toString());
        lista.print();
        System.out.println("Momentalna dolzina na listata: " + lista.size());
    }
}
