public class FDcalc {
    public static void main(String[] args) {
        
        //FD Calculator
        
               
                double principalAmt = 100000; 
                double annualIntRate = 6.5; 
                int years = 5;
        
                
                int n = 4;
                double interestRatePerQuarter = annualIntRate / (n * 100);
        
                double maturityAmount = principalAmt * Math.pow(1 + interestRatePerQuarter, n * years);
        
                System.out.println("Investment Duration: " + years + " years");
                System.out.println("Maturity Amount after " + years + " years: " + maturityAmount);
            }
        }
        
    
