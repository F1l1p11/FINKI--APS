import java.util.Scanner;

public class MergeSort {
    void sortAndMerge (int [] array, int n) {
        int mid = n / 2;
        int []tempLeft =  new int[mid];
        int []tempRight =  new int[mid+1];
        for (int i=0; i<mid; i++) {
            for (int j = i + 1; j < mid; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
            tempLeft[i] = array[i];
        }
        for (int i=mid; i<n; i++) {
            for (int j=i+1; j<n; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
            tempRight[i-mid] = array[i];
        }

        int left = 0;
        int right = 0;

        for (int i = 0; i < n; i++) {
            if (left < mid && right < n - mid) {
                if (tempLeft[left] < tempRight[right]) {
                    array[i] = tempLeft[left];
                    left++;
                } else {
                    array[i] = tempRight[right];
                    right++;
                }
            } else if (left == mid) {
                array[i] = tempRight[right];
                right++;
            } else if (right == n - mid) {
                array[i] = tempLeft[left];
                left++;
            }
        }
    }

    public static void main (String[] args) {
        MergeSort ms = new MergeSort();
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int [] array = new int[n];

        for (int i=0; i<n; i++) {
            array[i] = sc.nextInt();
        }

        ms.sortAndMerge(array, n);

        for (int i=0; i<n; i++) {
            System.out.print(array[i] + " ");
        }
    }
}