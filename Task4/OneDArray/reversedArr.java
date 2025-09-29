//package Task4.OneDArray;
import java.util.Arrays;

public class reversedArr {
    public static void main(String[] args) {
        
        int[] arr = {10,20,30,40,50,60};
        System.out.println("Original Array:"+ Arrays.toString(arr));

        int[] reversedArr = new int[arr.length];
        int index=arr.length-1;

        for(int value : arr){
         reversedArr[index--]=value;
        }
        System.out.println("Reversed Array: " + Arrays.toString(reversedArr));
    }
}
