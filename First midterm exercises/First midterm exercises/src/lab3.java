import java.util.Scanner;
import java.util.Arrays;

public class lab3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        Arrays.sort(array);
        boolean found = false;
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == m) {
                System.out.println(mid);
                found = true;
                break;
            } else if (array[mid] > m) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        if (!found) {
            System.out.println("Ne postoi");
        }
    }
}
//// Classic recursive binary search assuming array is sorted
//private static int binarySearch(int[] arr, int left, int right, int x) {
//    if (left > right) return -1;
//    int mid = left + (right - left) / 2;
//    if (arr[mid] == x) return mid;
//    else if (arr[mid] > x) return binarySearch(arr, left, mid - 1, x);
//    else return binarySearch(arr, mid + 1, right, x);
//}
//}