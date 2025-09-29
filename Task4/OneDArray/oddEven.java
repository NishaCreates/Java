import java.util.Scanner;

public class oddEven {
    public static void main(String[] args) {
       
             
                // int[] numbers = {10, 21, 32, 43, 54, 65, 76, 87, 98};
        
               
                // for (int number : numbers) {
                   
                //     if (number % 2 == 0) {
                //         System.out.println(number + " is even.");
                //     } else {
                //         System.out.println(number + " is odd.");
                //     }
                // }

             
        Scanner scanner = new Scanner(System.in);
        
       System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        
       int[] numbers = new int[size];
        
       System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int number : numbers) {
           
            if (number % 2 == 0) {
                System.out.println(number + " is even.");
            } else {
                System.out.println(number + " is odd.");
            }
        }
        
       scanner.close();
    }
}

            
   
