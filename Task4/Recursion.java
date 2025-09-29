package Task4;

public class Recursion {
    public static void main(String[] args) {
        
    //Recursion is the technique of making a function call itself
    //     int result=sum(10);
    //     System.out.println(result);
    // }
    // public static int sum(int k){
    //       if(k>0){
    //         return k+sum(k-1);
    //       }
    //       else{
    //         return 0;
    //       }

    //Halting Condition

    int result = sum(5,10);
    System.out.println(result);
}
public static int sum(int start,int end){
    if(end>start){
        return end + sum(start,end-1);
    }
    else{
        return end;
    }
}
}
