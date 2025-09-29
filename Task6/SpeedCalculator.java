//Method Overloading

public class SpeedCalculator {

    public double calculateSpeed(double distance, double time) {
        if (time == 0) {
            throw new IllegalArgumentException("Time cannot be zero.");
        }
        return distance / time; // Speed = Distance / Time
    }

    public double calculateDistance(double speed, double time) {
        return speed * time; // Distance = Speed * Time
    }

    public double calculateTime(double distance, double speed) {
        if (speed == 0) {
            throw new IllegalArgumentException("Speed cannot be zero.");
        }
        return distance / speed; // Time = Distance / Speed
    }

    public static void main(String[] args) {
        SpeedCalculator calculator = new SpeedCalculator();

        double speed1 = calculator.calculateSpeed(100, 2);
        System.out.println("Speed: " + speed1 + " km/h");

        double distance1 = calculator.calculateDistance(50, 2); 
        System.out.println("Distance: " + distance1 + " km");

        double time1 = calculator.calculateTime(100, 50);
        System.out.println("Time: " + time1 + " hours");
    }
}

