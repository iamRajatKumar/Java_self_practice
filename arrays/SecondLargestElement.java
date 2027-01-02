package arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = { 7,7,7 };
        int secondLargest = findSecondLargest(arr);
        System.out.println("The second largest element in the array is: " + secondLargest);
    }

    public static int findSecondLargest(int[] arr) {

        if (arr == null) {
            throw new NullPointerException("Array cannot be null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;
        boolean validSecondMax = false;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
                validSecondMax = true;
            } else if (arr[i] != max && (!validSecondMax || arr[i] > secondMax)) {
                secondMax = arr[i];
            }
        }
        if (!validSecondMax) {
            throw new IllegalArgumentException(
                 "Second largest distinct element does not exist"
            );
        }
        return secondMax;
    }
}
