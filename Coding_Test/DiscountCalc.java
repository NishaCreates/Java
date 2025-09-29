public class DiscountCalc {
    public static void main(String[] args) {
        
        double purchaseAmount = 2000.00;
        double discountPercentage;
        double discountAmount;
        double finalAmount;
        
        if(purchaseAmount>=500){
            discountPercentage = 20.00;
        }
        else if(purchaseAmount>=300){
            discountPercentage = 15.00;
        }
        else if(purchaseAmount>=100){
            discountPercentage = 10.00;
        }
        else{
            discountPercentage = 5.00;
        }

        discountAmount = (discountPercentage/100)*purchaseAmount;
        finalAmount = purchaseAmount - discountAmount;

        System.out.println("Purchase Amount: $" + purchaseAmount);
        System.out.println("Discount Percentage: " + discountPercentage + "%");
        System.out.println("Discount Amount: $" + discountAmount);
        System.out.println("Final Amount after Discount: $" + finalAmount);
        
    }
}
