public class Atm {
    public static void main(String[] args) {
        
        double accountBalance = 50000;
        System.out.println("Current Balance is : " + accountBalance );

       //withdraw1
        double withdrawamount1=4000;
        if(withdrawamount1<=0){
            System.out.println("Invalid Amount.Please enter a positive value:");
        }
        else if(withdrawamount1>accountBalance){
            System.out.println("Insufficient Balance.Current Balance is $: "+ accountBalance);
        }
        else{
            accountBalance -= withdrawamount1 ;
            System.out.println("withdrawal of $ " + withdrawamount1 + " is success.New balance is : $ "+ accountBalance);
        }

         //withdraw2
         double withdrawamount2=2000;
         if(withdrawamount2<=0){
             System.out.println("Invalid Amount.Please enter a positive value:");
         }
         else if(withdrawamount2>accountBalance){
             System.out.println("Insufficient Balance.Current Balance is $: "+ accountBalance);
         }
         else{
             accountBalance -= withdrawamount2 ;
             System.out.println("withdrawal of $ " + withdrawamount2 + " is success.New balance is : $ "+ accountBalance);
         }

          //withdraw3
        double withdrawamount3=0;
        if(withdrawamount3<=0){
            System.out.println("Invalid Amount.Please enter a positive value.");
        }
        else if(withdrawamount3>accountBalance){
            System.out.println("Insufficient Balance.Current Balance is $: "+ accountBalance);
        }
        else{
            accountBalance -= withdrawamount3 ;
            System.out.println("withdrawal of $ " + withdrawamount3 + " is success.New balance is : $ "+ accountBalance);
        }

        System.out.println("Final Balance : $" + accountBalance);
    }
}
