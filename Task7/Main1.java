class Outer {
    private String outerMessage = "Hello from Outer class!";

    // Inner class
    class Inner {
        public void displayInnerMessage() {
            System.out.println("Inner class accessing: " + outerMessage);
        }
    }

    public void createInnerClass() {
        Inner inner = new Inner(); 
        inner.displayInnerMessage();  
    }
}
public class Main1 {
    public static void main(String[] args) {
        Outer outer = new Outer(); 
        outer.createInnerClass();  
    }
}
