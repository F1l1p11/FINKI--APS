import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class lab1 {
    static class Student {
        String name;
        int documents;       // 1 if needs to go to documents queue
        int index;           // 1 if needs index queue
        int documentsMiddle; // 1 if needs documentsMiddle queue

        public Student(String name, int documents, int index, int documentsMiddle) {
            this.name = name;
            this.documents = documents;
            this.index = index;
            this.documentsMiddle = documentsMiddle;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        Queue<Student> inputQueue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().split(" ");
            String name = input[0];
            int doc = Integer.parseInt(input[1]);
            int idx = Integer.parseInt(input[2]);
            int docMid = Integer.parseInt(input[3]);
            inputQueue.add(new Student(name, doc, idx, docMid));
        }

        Queue<Student> docQueue = new LinkedList<>();
        Queue<Student> indexQueue = new LinkedList<>();
        Queue<Student> docMidQueue = new LinkedList<>();
        Queue<Student> finished = new LinkedList<>();

        // Move students to their first required queue
        while (!inputQueue.isEmpty()) {
            Student s = inputQueue.poll();
            if (s.documents == 1) docQueue.add(s);
            else if (s.index == 1) indexQueue.add(s);
            else if (s.documentsMiddle == 1) docMidQueue.add(s);
            else finished.add(s);
        }

        // Simulate processing queues
        while (!docQueue.isEmpty() || !indexQueue.isEmpty() || !docMidQueue.isEmpty()) {
            // Serve documents queue (2 per round)
            int count = Math.min(2, docQueue.size());
            for (int i = 0; i < count; i++) {
                Student s = docQueue.poll();
                s.documents = 0; // finished document queue
                if (s.index == 1) indexQueue.add(s);
                else if (s.documentsMiddle == 1) docMidQueue.add(s);
                else finished.add(s);
            }

            // Serve index queue (3 per round)
            count = Math.min(3, indexQueue.size());
            for (int i = 0; i < count; i++) {
                Student s = indexQueue.poll();
                s.index = 0;
                if (s.documentsMiddle == 1) docMidQueue.add(s);
                else finished.add(s);
            }

            // Serve documentsMiddle queue (1 per round)
            if (!docMidQueue.isEmpty()) {
                Student s = docMidQueue.poll();
                s.documentsMiddle = 0;
                finished.add(s);
            }
        }

        // Print students in order they finish
        while (!finished.isEmpty()) {
            System.out.println(finished.poll().name);
        }
    }
}
