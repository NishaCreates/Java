public class Number_range {

    public static void main(String[] args) {
      
        int[] testNumbers = {7, 22, 60, 230, -5};
        
       
        for (int num : testNumbers) {
           
            String category;
            if (num <= 10) {
                category = "Small";
            } else if (num <= 100) {
                category = "Medium";
            } else {
                category = "Large";
            }
            
            System.out.println("Number " + num + " is categorized as: " + category);
        }
    }
}

        
    

