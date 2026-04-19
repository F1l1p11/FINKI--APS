import java.util.Scanner;
public class fuckingAround {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        OBHT<String,OBHT<String,String>> mainTable = new OBHT<>(2*n);
        for (int i = 0; i < n; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            String name = data[0];
            String country = data[1];

            int index = mainTable.search(name);

            if (index == -1) {
                OBHT<String,String> inner = new OBHT<>(10);
                inner.insert (country, "1");
                mainTable.insert (name, inner);
            } else {
                OBHT<String,String> node = mainTable.getBucket(index).value;
                node.insert (country, "1");
            }
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String input = sc.nextLine();
            String[] data = input.split(" ");
            String name = data[0];

            int index =  mainTable.search(name);

            boolean banned = false;

            if (index == -1) {
                System.out.println ("ALLOWED");
            } else {
                OBHT<String,String> inner = mainTable.getBucket(index).value;
                for (int j = 1; j < data.length; j++) {
                    int indexInner = inner.search(data[j]);
                    if (indexInner != -1) {
                        banned = true;
                        break;
                    }
                }
            }

            if (banned) {
                System.out.println ("BLOCKED");
            } else {
                System.out.println ("ALLOWED");
            }
        }
    }
}

//import java.util.Scanner;
//public class first {
//    public static void main (String[] args) {
//        Scanner sc = new Scanner (System.in);
//        int n = sc.nextInt();
//        sc.nextLine();
//        //OBHT <String,String> t2
//        OBHT <String,String> table = new OBHT<>(n*2);
//        for (int i = 0; i < n; i++) {
//            String input = sc.nextLine();
//            String[] data = input.split(" ");
//            String name = data[0];
//            String country = data[1];
//
//            int index = table.search(name);
//            if (index == -1) {
//                table.insert(name,country);
//            } else {
//                MapEntry <String, String> node = table.getBucket(index);
//                String temp = node.value;
//                temp = temp + " " + country;
//                table.insert(name,temp);
//            }
//        }
//        int m = sc.nextInt();
//        sc.nextLine();
//        for (int i = 0; i < m; i++) {
//            boolean something = false;
//            String input = sc.nextLine();
//            String[] data = input.split(" ");
//            String name = data[0];
//
//            int index = table.search(name);
//            MapEntry <String, String> node = table.getBucket(index);
//            String temp = node.value;
//            String[] ttt = temp.split(" ");
//            for (int j = 1; j < data.length; j++) {
//                for (int k = 0; k < ttt.length; k++) {
//                    if (data[j].equals(ttt[k])) {
//                        something = true;
//                    }
//                }
//            }
//            if (!something) {
//                System.out.println("ALLOWED");
//            } else {
//                System.out.println("BLOCKED");
//            }
//        }
//    }
//}

//import java.util.*;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        sc.nextLine();
//
//        // person → set of banned countries
//        HashMap<String, HashSet<String>> bans = new HashMap<>();
//
//        for (int i = 0; i < n; i++) {
//            String person = sc.next();
//            String country = sc.next();
//            sc.nextLine();
//
//            bans.putIfAbsent(person, new HashSet<>());
//            bans.get(person).add(country);
//        }
//
//        int m = sc.nextInt();
//        sc.nextLine();
//
//        for (int i = 0; i < m; i++) {
//
//            String line = sc.nextLine();
//            String[] parts = line.split("\\s+");
//
//            String person = parts[0];
//
//            // Person has no bans → free to travel
//            if (!bans.containsKey(person)) {
//                System.out.println("ALLOWED");
//                continue;
//            }
//
//            HashSet<String> bannedSet = bans.get(person);
//            boolean blocked = false;
//
//            for (int j = 1; j < parts.length; j++) {
//                if (bannedSet.contains(parts[j])) {
//                    blocked = true;
//                    break;
//                }
//            }
//
//            if (blocked) System.out.println("BLOCKED");
//            else System.out.println("ALLOWED");
//        }
//    }
//}