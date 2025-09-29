class A {
    public int publicVar = 10;
    protected int protectedVar = 20;
    int defaultVar = 30; // Default
    private int privateVar = 40;

    void display() {
        // All variables are accessible within the same class
        System.out.println("Public: " + publicVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Default: " + defaultVar);
        System.out.println("Private: " + privateVar);
    }
}

class B {
    void displayB() {
        A obj = new A();
        // Can access public, protected, and default, but not private
        System.out.println("Public: " + obj.publicVar);
        System.out.println("Protected: " + obj.protectedVar);
        System.out.println("Default: " + obj.defaultVar);
        // System.out.println("Private: " + obj.privateVar); // Not accessible
    }
}

public class TestAccessModifiers {
    public static void main(String[] args) {
        A objA = new A();
        objA.display();

        B objB = new B();
        objB.displayB();
    }
}
