public class PPFcalc {
    public static void main(String[] args) {
        
        //PPF Calculator

        double annualContribution = 50000;  
        double interestRate = 7.1;         
        int years = 15;                     
        
        double maturityAmount = 0;
        for (int i = 0; i < years; i++) 
        {
        maturityAmount = (maturityAmount + annualContribution) * (1 + (interestRate / 100));
        }
        
               
        System.out.println("Annual Contribution: " + annualContribution);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Investment Duration: " + years + " years");
        System.out.println("Maturity Amount after " + years + " years: " + maturityAmount);
    }
}
