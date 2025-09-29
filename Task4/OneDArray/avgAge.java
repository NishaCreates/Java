package Task4.OneDArray;

public class avgAge {
    public static void main(String[] args) {
   
          //Sum and Avg

        int ages[]={20,22,18,35,48,26,87,70};
        float avg,sum = 0;
        int length = ages.length;

        for(int age:ages){
            sum += age;
            System.out.println(sum);
        }
        avg=sum/length;
        System.out.println("The average age is : "+ avg);

     

    }
}
