public class primeNumbers {
    public static void main(String[] args) {
        
        int limit=100;
        int number;

        System.out.println("The Prime Numbers upto "+limit + " are :" );
        
        for(number=2;number<=limit;number++){
            if(isPrime(number)){
                System.out.print(number+" ");
            }
        }  
    }
    public static boolean isPrime(int number){
            if(number<=1){
                return false;
            }
          for(int i=2;i<=Math.sqrt(number);i++){
          if(number %i == 0){
            return false;
          }
    }
            
          return true;
}
}

    


