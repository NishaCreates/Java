public class ShoppingCartTotal {
    public static void main(String[] args) {
      
                
                double[] prices = {10.0, 20.0, 15.0, 5.0}; 
                int[] quantities = {2, 1, 3, 4};
        
                double discountThreshold = 50.0; 
                double discountRate = 0.10; 
        
               
                double totalCost = 0.0;
                for (int i = 0; i < prices.length; i++) {
                    totalCost += prices[i] * quantities[i];
                }
        
               
                if (totalCost > discountThreshold) {
                    totalCost *= (1 - discountRate);
                }
        
              
                System.out.println("Total Cost after discount: "+ totalCost);
            }
        }

