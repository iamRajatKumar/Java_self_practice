package arrays;

public class SmallestElement {

public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7 };
        int smallest = findSmallestElement(arr);
        System.out.println("The smallest element in the array is: " +smallest);
    }

    public static int findSmallestElement(int[] arr) {
        
        if(arr == null){
            throw new NullPointerException("Array cannot be null");
        }

        if(arr.length == 0){
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        int min = Integer.MAX_VALUE;
        for(int i = 1; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i]; 
            }
        }
        return min;
    }
}

