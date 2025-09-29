public class Alphabet1 {
    public static void main(String[] args) {
        char ch = '&';
        
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println(ch + " is an Alphabet.");
        }
         else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " is a Number.");
        } 
         else {
            System.out.println(ch + " is a Special Character.");
        }
    }
}

