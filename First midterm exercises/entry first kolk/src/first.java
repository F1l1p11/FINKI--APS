import java.util.Scanner;
public class first {
    static class task {
        int id;
        int hours;
        int priority;
        task (int id, int hours, int priority) {
            this.id = id;
            this.hours = hours;
            this.priority = priority;
        }
    }
    public static void main(String[] args) {
        //id hours priority
        DLL<task> todo =  new DLL<>();

        DLL<task> ip =  new DLL<>();

        Scanner sc = new Scanner(System.in);

        int n  = sc.nextInt();
        int m  = sc.nextInt();

        for (int i = 0; i < n; i++) {
            todo.insertLast(new task(sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }

        for (int i = 0; i < m; i++) {
            ip.insertLast(new task(sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }

        DLLNode<task> temp = todo.getFirst();
        DLLNode<task> mostImportant = null;
        int max = 0;
        while (temp != null) {
            task t = temp.element;
            int priority = 2 * t.hours * t.priority;
            if (priority > max) {
                max = priority;
                mostImportant = temp;
            }
            temp = temp.succ;
        }
        task tmp = mostImportant.element;
        ip.insertFirst(tmp);
        todo.delete(mostImportant);

        DLLNode<task> tempIp = ip.getFirst();
        DLLNode<task> leastImportant = null;
        int min = Integer.MAX_VALUE;
        while (tempIp != null) {
            task t = tempIp.element;
            int priority = 2 * t.hours * t.priority;
            if (priority < min) {
                min = priority;
                leastImportant = tempIp;
            }
            tempIp = tempIp.succ;
        }
        ip.delete(leastImportant);
        task smth = leastImportant.element;
        todo.insertLast(smth);


        DLLNode<task> ttt = todo.getFirst();
        DLLNode<task> tttt = ip.getFirst();
        while (ttt != null) {
            task t = ttt.element;
            System.out.print(t.id + " ");
            ttt = ttt.succ;
        }
        System.out.println();
        while (tttt != null) {
            task t = tttt.element;
            System.out.print(t.id + " ");
            tttt = tttt.succ;
        }
    }
}
