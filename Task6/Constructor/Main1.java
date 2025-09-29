//package Task6.Constructor;
//package Task6;

class LeapYear {
    int year;

    public LeapYear() {
        year = 2024; 
    }

       public void checkLeapYear() {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}

public class Main1 {
    public static void main(String[] args) {
        LeapYear check = new LeapYear();

        check.checkLeapYear();
    }
}

