import java.util.Scanner; 

class InputExample {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Enter an integer: ");
        int intValue = scanner.nextInt();
        System.out.println("You entered the integer: " + intValue);

       
        System.out.print("Enter a float: ");
        float floatValue = scanner.nextFloat();
        System.out.println("You entered the float: " + floatValue);

        scanner.nextLine();

        System.out.print("Enter a string: ");
        String strValue = scanner.nextLine();
        System.out.println("You entered the string: " + strValue);

        scanner.close();
    }
}

