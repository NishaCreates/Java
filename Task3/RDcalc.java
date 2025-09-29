public class RDcalc {
   public static void main(String[] args) {
    
            //RD Calculator
           
            double principal = 5000; 
            double InterestRate = 6.5; 
            int months = 24; 
    
            double quarterlyIntRate = InterestRate / 4 / 100;
            double maturityAmount = 0;
    
            for (int i = 0; i < months; i++) {
              
                int quartersRemaining = (months - i + 2) / 3;
                maturityAmount += principal * Math.pow(1 + quarterlyIntRate, quartersRemaining);
            }
            System.out.println("Monthly Deposit: " + principal);
            System.out.println("Annual Interest Rate: " + InterestRate + "%");
            System.out.println("Investment Duration: " + months + " months");
            System.out.println("Maturity Amount after " + months + " months: " + maturityAmount);
        }
    }
    
