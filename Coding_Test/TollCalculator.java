public class TollCalculator {
    public static void main(String[] args) {
        
        String vehicleType = "Truck";
         double distance = 50.0;
         double rateperkm = 0;
         
         switch(vehicleType.toLowerCase()){
           case "car":
           rateperkm = 0.50;
           break;

           case "truck":
           rateperkm = 1.0;
           break;

           case "motocycle":
           rateperkm = 1.0;
           break;

           default:
           System.out.println("Unknown Vehicle Type.");
           return;
         }

         double tollcost = rateperkm * distance;
         System.out.println("The tollcost for "+ vehicleType + " travelling " + distance + " km is $ " + tollcost);

         
    }
}



