package Task4;

 public class ExceptionHandling {
    public static void main(String[] args) {
        
        //Arithmetic Exception
        // try{
        //     int a = 30,b = 0;
        //     int c = a/b;
        //     System.out.println("Result = "+ c);
        // }
        // catch(ArithmeticException e){
        //     System.out.println("can't divide a number by 0");
        // }

        //Null Pointer Exception

        // try{
        //     String a = null;
        //     System.out.println(a.charAt(0));
        // }
        // catch(NullPointerException e){
        //     System.out.println("NullPointerException..");
        // }

        //StringIndexOutOfBoundException

        try{
            String a = "This is like chipping"; //length is 22
            char c =a.charAt(24);//accessing 25th element
            System.out.println(c);
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("StringIndexOutOfBoundsException");
        }
    }
}
