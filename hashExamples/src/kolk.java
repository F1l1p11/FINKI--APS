import java.util.*;

public class kolk {
    static class Info {
        String model;
        String operator;

        Info(String model, String operator) {
            this.model = model;
            this.operator = operator;
        }

        void print () {
            System.out.println("Model: " + model);
            System.out.println("Number: " + operator);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        OBHT<String,Info> hashTable = new OBHT<>(n*2);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] line =  sc.nextLine().split(" ");
            Info temp = new Info(line[1],line[2]);
            hashTable.insert(line[0],temp);
            list.add(line[0]);
        }
        int w = sc.nextInt();
        sc.nextLine();
        while (true) {
            String[] line =  sc.nextLine().split(" ");
            int weight = Integer.parseInt(line[0]);
            String model = line[1];
            if (weight == -1) {
                break;
            } else if (weight < w) {
                int index = hashTable.search(model);
                Info temp = hashTable.getBucket(index).value;
                temp.print();
            }
        }
    }
}
