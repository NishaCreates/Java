// Define the enum for days of the week
enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}

public class EnumSwitchExample {
    public static void main(String[] args) {
        Day today = Day.WEDNESDAY;

        switch (today) {
            case SUNDAY:
                System.out.println("It's Sunday! Time to relax.");
                break;
            case MONDAY:
                System.out.println("It's Monday! Back to work.");
                break;
            case TUESDAY:
                System.out.println("It's Tuesday! Keep going.");
                break;
            case WEDNESDAY:
                System.out.println("It's Wednesday! Halfway there.");
                break;
            case THURSDAY:
                System.out.println("It's Thursday! Almost the weekend.");
                break;
            case FRIDAY:
                System.out.println("It's Friday! Weekend is near.");
                break;
            case SATURDAY:
                System.out.println("It's Saturday! Enjoy your day off.");
                break;
            default:
                System.out.println("Invalid day.");
        }
    }
}

