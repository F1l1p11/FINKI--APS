public class something {
    public static void main (String[] args) {
        MySLL<Integer> array = new MySLL<Integer>();

        array.insertLast(1);
        array.insertLast(2);
        array.insertLast(3);

        System.out.println(array.toString());

        array.myMirror();

        System.out.println(array.toString());
    }
}
