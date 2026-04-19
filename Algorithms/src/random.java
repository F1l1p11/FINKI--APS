import java.util.Scanner;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Stack;
import java.util.Queue;
import java.util.Arrays;
public class random {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        int[] tempArray = new int [n];
        int result = 0;
        for (int i = 0; i < n; i++) {
            int max = 0;
            for (int j = 0; j < i; j++) {
                if (array[i] < array[j]) {
                    max = Math.max(max, tempArray[j]);
                }
            }
            tempArray[i] = max + 1;
            result = Math.max(result, tempArray[i]);
        }

        System.out.println(result);
        }
    }
