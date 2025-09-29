// class Array1 {
//     public static void main(String args[]) {
//     int month_days[];
//     month_days = new int[12];
//     month_days[0] = 31;
//     month_days[1] = 28;
//     month_days[2] = 31;
//     month_days[3] = 30;
//     month_days[4] = 31;
//     month_days[5] = 30;
//     month_days[6] = 31;
//     month_days[7] = 31;
//     month_days[8] = 30;
//     month_days[9] = 31;
//     month_days[10] = 30;
//     month_days[11] = 31;
//     System.out.println("April has " + month_days[3] + " days.");
//     }
//    }


// class Array1 {
//     public static void main(String args[]) {
//     int month_days[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31,
//     30, 31 };
//     System.out.println("April has " + month_days[3] + " days.");
//     }
//    }


import java.util.Scanner;

class Array1 {
    public static void main(String args[]) {
        int month_days[] = new int[12];

        Scanner scanner = new Scanner(System.in);
        String[] months = { "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December" };

        for (int i = 0; i < 12; i++) {
            System.out.print("Enter the number of days in " + months[i] + ": ");
            month_days[i] = scanner.nextInt();
        }
        System.out.println("April has " + month_days[3] + " days.");
        
        scanner.close();
    }
}
