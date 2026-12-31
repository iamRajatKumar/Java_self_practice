package arrays;

import java.util.Arrays;

public class MinMaxInArray {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7 };
        System.out.println(Arrays.toString(findMinAndMax(arr)));
    }

    public static int[] findMinAndMax(int[] arr) {

        // Your implementation
        if(arr == null){
            throw new NullPointerException("Array cannot be null");
        }

        if(arr.length == 0){
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        int min = arr[0];
        int max = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i]; 
            }else if(arr[i]> max){
                max = arr[i];
            }
        }
        int[] newArr={min,max};

        return newArr;

    }
}
