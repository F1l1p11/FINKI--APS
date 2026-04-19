import java.util.Scanner;

public class second {

    static class Best {
        int costumers;
        String name;
        String surname;
        int budget;
        String ipAddress;
        int price;
        int biggestBudget;

        public Best (int costumers, String name, String surname, int budget, String ipAddress, int price) {
            this.costumers = costumers;
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ipAddress = ipAddress;
            this.price = price;
            biggestBudget = budget - price;
        }

        public void print (String city) {
            System.out.println ("City: " + city + " has the following number of customers: " +  this.costumers);
            System.out.println ("The user who spent the most purchasing for that city is: ");
            System.out.println (name + " " + surname + " with salary " + budget + " from address " + ipAddress + " who spent " + price);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        OBHT<String,Best> table = new OBHT <>(n*2+1);
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] data = line.trim().split("\\s+");
            String name = data[0];
            String surname = data[1];
            int budget = Integer.parseInt(data[2]);
            String ipAddress = data[3];
            String time =  data[4];
            String city = data[5];
            int price = Integer.parseInt(data[6]);
            int index = table.search(city);

            if (index == -1) {
                if (budget - price >= 0) {
                    Best temp = new Best (1,name,surname,budget,ipAddress,price);
                    table.insert(city,temp);
                }
            } else {
                MapEntry<String,Best> node = table.getBucket(index);
                Best something = node.value;
                if (price > something.price && (budget - price >= 0)) {
                    something.costumers++;
                    something.name = name;
                    something.surname = surname;
                    something.budget = budget;
                    something.ipAddress = ipAddress;
                    something.price = price;
                } else if (budget - price >= 0) {
                    something.costumers ++;
                }
            }
        }
        sc.nextLine();
        int m =  sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            String city = data[5];

            int index = table.search(city);

            MapEntry<String,Best> node = table.getBucket(index);
            Best something = node.value;

            something.print (city);

            System.out.println();
        }
    }
}
