import java.util.Scanner;

public class Day10 {
    public static void main(String[] args) {
        
        // Scanner answer = new Scanner(System.in);
        // System.out.println("Enter the User Name ");

        // String userName=answer.nextLine();
        // System.out.println("User Name - "+ userName);

        // Scanner answer = new Scanner(System.in);
        // System.out.println("Enter the Age ");

        // int Age = answer.nextInt();
        // System.out.println("Age - "+ Age);

        //voting Elligibility
        // if(Age >= 18){
        //     System.out.println("Elligible for voting");
        // }
        // else{
        //     System.out.println("Not elligible for voting");
        // }

        //nextBooleAN(),nextByte(),nextDouble(),
        //nextFloat(),nextInt(),nextLong(),nextShort()

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Name, Age, Email, address");
        String Name = sc.nextLine();
        int Age = sc.nextInt();
        sc.nextLine();  //clear the buffer
        String Email = sc.nextLine();
        //double Salary = sc.nextDouble();
        String address = sc.nextLine();
        System.out.println(Name);
        System.out.println(Age);
        System.out.println(Email);
        System.out.println(address);
        sc.close(); //close the scanner
  
        System.out.println("\nUser Information");
        System.out.println("Name: "+ Name);
        System.out.println("Age: "+ Age);
        System.out.println("Email: "+ Email);
        System.out.println("Address: "+ address);

        // Scanner scanner=new Scanner(System.in);
        // int number=scanner.nextInt();

        // System.out.println("Enter the number:"+ number);
        // System.out.println("Multiplication table for"+number+":");
        // for(int i=1;i<=12;i++){
        // System.out.println(number + "x" + i + "=" + (number * i));
        // }
        // scanner.close();
        // }


    }

