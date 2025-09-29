public class GSTcalc {
    public static void main(String[] args) {
        
         //GST Calculator

         double originalPrice = 1000;
         double gstRate = 18;         
         double gstAmount = (originalPrice * gstRate) / 100;
         double finalPrice = originalPrice + gstAmount;
 
         System.out.println("Original Price: " + originalPrice);
         System.out.println("GST Rate: " + gstRate + "%");
         System.out.println("GST Amount: " + gstAmount);
         System.out.println("Final Price (including GST): " + finalPrice);
    }
}
