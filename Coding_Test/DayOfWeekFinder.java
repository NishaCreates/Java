import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.DayOfWeek;

public class DayOfWeekFinder {
    public static void main(String[] args) {
        
        String inputDate = "2024-09-15";

        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
     
        try{
            LocalDate localDate = LocalDate.parse(inputDate,formatter);
            DayOfWeek dayofWeek = localDate.getDayOfWeek();

            System.out.println("The Day of the week is " + dayofWeek);
        }
        catch(Exception e){
           System.out.println("Invalid date format. Please use yyyy-MM-dd.");
        }

    }
}
