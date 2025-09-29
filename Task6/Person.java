//Access Modifiers

public class Person {
    public String fname = "Nisha";          // Accessible from anywhere
    private String lname = "Amikapathy";    // Accessible only within this class
    protected String email = "nisha123@gmail.com";  // Accessible within package and subclasses
    int age = 24;    // Default (package-private), accessible within the same package

    public static void main(String[] args) {
        Person myObj = new Person();
        System.out.println("First Name: " + myObj.fname);   // Accessible
        System.out.println("Last Name: " + myObj.lname);    // Accessible within the same class
        System.out.println("Email: " + myObj.email);        // Accessible
        System.out.println("Age: " + myObj.age);            // Accessible
    }
}

