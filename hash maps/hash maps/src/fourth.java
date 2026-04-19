import java.util.Scanner;

public class fourth {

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

        public void print (String ip) {
            System.out.println ("IP network: " + ip + " has the following number of customers: ");
            System.out.println (this.costumers);
            System.out.println ("The user who logged on earliest after noon from that city is:");
            System.out.println (name + " " + surname + " with salary " + budget + " from address " + ipAddress + " who logged in at " + time);
        }
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        OBHT<String, Best> table = new OBHT <>(n*2+1);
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
            String[] tempIp = ipAddress.split("\\.");
            String inputIp = tempIp[0] + "." +  tempIp[1] + "." + tempIp[2];
            int index = table.search(inputIp);
            int inputHour = Integer.parseInt(time.charAt(0) + "" + time.charAt(1));
            int inputMinutes = Integer.parseInt(time.charAt(3) + "" + time.charAt(4));
            if (index == -1) {
                if (inputHour >= 12) {
                    Best temp = new Best(1,name,surname,budget,ipAddress,price, time);
                    table.insert(inputIp,temp);
                }
            } else {
                MapEntry<String, Best> node = table.getBucket(index);
                Best something = node.value;
                int currentHour = Integer.parseInt(something.time.charAt(0) + "" + something.time.charAt(1));
                int currentMinutes = Integer.parseInt(something.time.charAt(3) + "" + something.time.charAt(4));
                if ((currentHour > inputHour || (currentHour == inputHour && currentMinutes > inputMinutes)) && inputHour >= 12) {
                    something.costumers++;
                    something.name = name;
                    something.surname = surname;
                    something.budget = budget;
                    something.ipAddress = ipAddress;
                    something.price = price;
                    something.time = time;
                } else if (inputHour >= 12) {
                    something.costumers++;
                }
            }
        }
        sc.nextLine();
        int m =  sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] data = line.split("\\s+");
            String[] tempIp = data[3].split("\\.");
            String inputIp = tempIp[0] + "." +  tempIp[1] + "." + tempIp[2];

            int index = table.search(inputIp);

            MapEntry<String, Best> node = table.getBucket(index);
            Best something = node.value;

            something.print (inputIp);

            System.out.println();
        }
    }
}
