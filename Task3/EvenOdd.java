public class EvenOdd {
    public static void main(String[] args) {
        
        int limit = 100;
        System.out.println("Even numbers upto "+ limit + "are:");
        for(int i=1;i<=limit;i++){
            if(i%2==0){
              System.out.print(i +" ");
            }
        }
        System.out.println("Odd numbers upto "+ limit + "are:");
        for(int i=1;i<=limit;i++){
            if(i%2!=0){
              System.out.print(i +" ");
            }
    }
}
}
