package Task4.OneDArray;

public class largestNumber {
    public static void main(String[] args) {
        
        int[] numbers={30,25,67,34,15,89,22};
        int largerNum=numbers[0];
       for(int number:numbers){
              if(number>largerNum){
                largerNum=number;
              }
            }
                System.out.println("The largest number is "+largerNum);
              
       }
    }

