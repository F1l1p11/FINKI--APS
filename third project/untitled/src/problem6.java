//import java.util.Scanner;
//import java.util.Queue;
//import java.util.Stack;
//import java.util.LinkedList;
//public class problem6 {
//    public static void something (int n) {
//        Queue<Integer> deck = new LinkedList<>();
//        Stack<Integer> shuffle = new Stack<>();
//        for (int i = 0; i < 51; i++) {
//            deck.add(i+1);
//        }
//
//        int counter = 0;
//
//        do {
//            for (int i = 7; i >= 1; i--) {
//                shuffle.add(deck.poll());
//            }
//
//            while (!shuffle.isEmpty()) {
//                deck.add(shuffle.pop());
//                deck.add(deck.poll());
//            }
//
//            counter++;
//        } while (deck.peek() != n);
//
//        System.out.println(counter);
//    }
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        something(n);
//    }
//}

import java.util.Scanner;
public class problem6 {
    public static void solution (int n) {
        int [] array = new int [51];
        for (int i = 0; i < 51; i++) {
            array[i] = i+1;
        }
        int shuffles = 0;
        while (array[0] != n) {
            int [] tempArray = new int [7];
            int counter = 0;
            for (int j = 6; j >= 0; j--) {
                tempArray[counter] = array[j];
                counter++;
            }
            int [] tempArray2 = new int [7];
            counter = 0;
            for (int j = 7; j < 14; j++) {
                tempArray2[counter] = array[j];
                counter++;
            }
            counter = 0;
            for (int j = 14; j < 51; j++) {
                array[counter] = array[j];
                counter++;
            }

            int counter2 = 0;
            counter = 0;

            for (int j = 37; j < 51; j++) {
                if (j % 2 != 0) {
                    array[j]=tempArray[counter];
                    counter++;
                } else {
                    array[j]=tempArray2[counter2];
                    counter2++;
                }
            }
            shuffles++;
        }

        System.out.print(shuffles);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        solution(n);
    }
}