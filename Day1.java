package std;

import java.util.Arrays;

public class Day1 {
    public static void sortColors(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } 
            else if (arr[mid] == 1) {
                mid++;
            } 
            else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {0, 1, 2, 1, 0, 2, 1, 0},
            {2, 2, 2, 2},
            {0, 0, 0, 0},
            {1, 1, 1, 1},
            {2, 0, 1},
            {}
        };

        for (int[] testCase : testCases) {
            sortColors(testCase);
            System.out.println(Arrays.toString(testCase));
        }
    }
}
