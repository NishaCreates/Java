//Recursion
class Fibonacci {
  
    public int fibonacci(int n) {
        if (n == 0) 
        { 
            return 0;
        } else if (n == 1)
        {  
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2); 
        }
    }
}

public class CalcFibo {
    public static void main(String[] args) {
        Fibonacci fib = new Fibonacci();
        int number = 6; 
        int result = fib.fibonacci(number);
        
        System.out.println("Fibonacci of " + number + " is: " + result);
    }
}

