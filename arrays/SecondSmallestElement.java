package arrays;

public class SecondSmallestElement {
    public static void main(String[] args) {
        int[] arr = {-10, -20, -5, -30};
        int secondSmallest = findSecondSmallest(arr);
        System.out.println("The second smallest element in the array is: " + secondSmallest);
    }

    public static int findSecondSmallest(int[] arr) {

        if(arr == null) {
            throw new NullPointerException("Array cannot be null");
        }
        if(arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        int min = arr[0];
        int secondMin = Integer.MAX_VALUE;
        boolean validSecondMin = false;
        for(int i=1; i<arr.length; i++){
            if
        }

    }
}
