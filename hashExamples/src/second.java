import java.util.*;

public class second {

    static class Data {
        //Jovan Todorov 1000 10.73.112.200 15:30 Bitola 760
        String name;
        String surname;
        int budget;
        String ip;
        String time;
        String city;
        int price;
        int number;
        Data(String name, String surname, int budget, String ip, String time, String city, int price) {
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ip = ip;
            this.time = time;
            this.city = city;
            this.price = price;
            number = 1;
        }
        void print() {
            System.out.println("City: " + city + " has the following number of customers:");
            System.out.println(number);
            System.out.println("The user who spent the most purchasing for that city is:");
            System.out.println(name + " " + surname + " with salary " + budget + " from address " + ip + " who spent " + price);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        OBHT<String,Data> hashMap = new OBHT<>(n*2);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            int index = hashMap.search(data[5]);
            if (index == -1) {
                if (Integer.parseInt(data[2]) - Integer.parseInt(data[6]) >= 0) {
                    Data temp = new Data (data[0],data[1],Integer.parseInt(data[2]),data[3],data[4],data[5],Integer.parseInt(data[6]));
                    hashMap.insert(data[5],temp);
                }
            } else {
                if (Integer.parseInt(data[2]) - Integer.parseInt(data[6]) >= 0) {
                    MapEntry<String,Data> entry = hashMap.getBucket(index);
                    Data temp = entry.value;
                    temp.number++;
                    if (Integer.parseInt(data[6]) > temp.price) {
                        temp.name = data[0];
                        temp.surname = data[1];
                        temp.budget = Integer.parseInt(data[2]);
                        temp.ip = data[3];
                        temp.time = data[4];
                        temp.city = data[5];
                        temp.price = Integer.parseInt(data[6]);
                    }
                }
            }
        }
        sc.nextLine();
        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            int index = hashMap.search(data[5]);
            MapEntry<String,Data> entry = hashMap.getBucket(index);
            Data temp = entry.value;
            temp.print();
        }
    }
}
