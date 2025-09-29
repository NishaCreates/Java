public class CompoundInt {
    public static void main(String[] args) {
       
        double principal = 8000;  
        double rate = 0.05;       
        int timesCompounded = 4;  
        double time = 2;         
        double amount = principal * Math.pow(1 + (rate / timesCompounded), timesCompounded * time);
        double CI = amount - principal;
        
        System.out.println("The total amount is : " + amount);
        System.out.println("The compound interest is: " + CI);
    }
}
