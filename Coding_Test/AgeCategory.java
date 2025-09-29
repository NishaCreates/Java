public class AgeCategory {
    public static void main(String[] args) {
      int[] ages = {5,13,19,35,65,75};

    System.out.println("Age Category Identification:");

    for(int age : ages){
        String category;
        if(age>=0 && age<=12){
            category = "Child";
        }
        else if(age>=13 && age<=19){
            category = "Teenager";
        }
        else if(age>20 && age<=64){
            category = "Adult";
        }
        else if(age>=65){
            category = "Senior";
        }
        else{
            category = "Invalid age";
        }
        System.out.println("Age :" + age + " category :" + category);
    }
    
     }
}


