import java.util.Scanner;

public class third {

    static class Best {
        int costumers;
        String name;
        String surname;
        int budget;
        String ipAddress;
        int price;
        String time;

        public Best (int costumers, String name, String surname, int budget, String ipAddress, int price, String time) {
            this.costumers = costumers;
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ipAddress = ipAddress;
            this.price = price;
            this.time = time;
        }

        public void print (String city) {
            System.out.println ("City: " + city + " has the following number of customers: ");
            System.out.println (this.costumers);
            System.out.println ("The user who logged on earliest after noon from that city is:");
            System.out.println (name + " " + surname + " with salary " + budget + " from address " + ipAddress + " who logged in at " + time);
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
            String sssssss = time.charAt(0) + "" + time.charAt(1);
            int integerHour = Integer.parseInt(sssssss);
            if (index == -1) {
                if (integerHour >= 12) {
                    Best temp = new Best (1,name,surname,budget,ipAddress,price, time);
                    table.insert(city,temp);
                }
            } else {
                MapEntry<String,Best> node = table.getBucket(index);
                Best something = node.value;
                String cak = something.time.charAt(0) + "" + something.time.charAt(1);
                int cakTime = Integer.parseInt(cak);
                int cakMinutes = Integer.parseInt(something.time.charAt(3) + "" + something.time.charAt(4));
                int integerMinutes = Integer.parseInt(time.charAt(3) + "" + time.charAt(4));
                if ((integerHour < cakTime || ((integerHour == cakTime && cakMinutes >= integerMinutes))) && (integerHour >= 12)) {
                    something.costumers++;
                    something.name = name;
                    something.surname = surname;
                    something.budget = budget;
                    something.ipAddress = ipAddress;
                    something.price = price;
                    something.time = time;
                } else if (integerHour >= 12) {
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
