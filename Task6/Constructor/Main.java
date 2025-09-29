//package Task6.Constructor;
//package Task6;

//Parameter Constructor

class OddEven {
    int num;

       public OddEven(int num) {
        this.num = num;
    }

    public void checkOddOrEven() {
        if (num % 2 == 0) {
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
       
        OddEven check = new OddEven(25);
        
        check.checkOddOrEven();
    }
}

    
