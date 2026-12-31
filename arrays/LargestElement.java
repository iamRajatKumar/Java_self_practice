package arrays;

public class LargestElement {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7 };
        int largest = findLargestElement(arr);
        System.out.println("The largest element in the array is: " + largest);
    }

    public static int findLargestElement(int[] arr) {
        
        if(arr == null){
            throw new NullPointerException("Array cannot be null");
        }

        if(arr.length == 0){
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        int max = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i]; 
            }
        }
        return max;
    }
}
