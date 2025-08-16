package std;

public class Day2 {
	public static int findMissingNumber(int[] arr) {
        int n = arr.length + 1; 
        long total = (long) n * (n + 1) / 2; 
        long arrSum = 0;

        for (int num : arr) {
            arrSum += num; 
        }

        return (int) (total - arrSum); 
    }

    public static void main(String[] args) {
        int[] test1 = {1, 2, 4, 5};
        System.out.println("Missing number: " + findMissingNumber(test1)); // 3

        int[] test2 = {2, 3, 4, 5};
        System.out.println("Missing number: " + findMissingNumber(test2)); // 1

        int[] test3 = {1, 2, 3, 4};
        System.out.println("Missing number: " + findMissingNumber(test3)); // 5

        int[] test4 = {1};
        System.out.println("Missing number: " + findMissingNumber(test4)); // 2

        // Large test case (1 to 999999)
        int n = 1000000;
        int[] bigArr = new int[n - 1];
        for (int i = 1; i < n; i++) {
            bigArr[i - 1] = i; 
        }
        System.out.println("Missing number: " + findMissingNumber(bigArr)); // 1000000
    }
}
