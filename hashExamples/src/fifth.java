import java.util.Scanner;

public class fifth {
    static class Data {
        String name;
        String surname;
        int budget;
        String ip;
        String time;
        String city;
        int price;
        int number;
        Data (String name, String surname, int budget, String ip, String time, String city, int price) {
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ip = ip;
            this.time = time;
            this.city = city;
            this.price = price;
            this.number = 1;
        }
        void print() {
            String[] ipData = ip.split("\\.");
            String ipAddr = ipData[0]+ "." +ipData[1]+ "." +ipData[2];
            System.out.println("IP network: " + ipAddr + " has the following number of users:");
            System.out.println(number);
            System.out.println("The user who spent the most from that network is:");
            System.out.println(name + " " + surname + " with salary " + budget + " from address " + ip + " who spent " + price);
            System.out.println();
        }
    }

    static public void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        OBHT<String, Data> hashMap = new OBHT<>(2*n);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            String[] ipData = data[3].split("\\.");
            String ip = ipData[0]+ "." +ipData[1]+ "." +ipData[2];
            int index = hashMap.search(ip);
            if (index == -1) {
                if (Integer.parseInt(data[2]) - Integer.parseInt(data[6]) >= 0) {
                    Data temp = new Data (data[0],data[1],Integer.parseInt(data[2]),data[3],data[4],data[5],Integer.parseInt(data[6]));
                    hashMap.insert(ip,temp);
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
        int m =  sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            String[] ipData = data[3].split("\\.");
            String ip = ipData[0]+ "." +ipData[1]+ "." +ipData[2];
            int index = hashMap.search(ip);
            MapEntry<String,Data> s = hashMap.getBucket(index);
            Data temp = s.value;
            temp.print();
        }
    }
}
