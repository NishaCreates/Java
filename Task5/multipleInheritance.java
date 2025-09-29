// Multiple Inheritance refers to a scenario where a class can inherit from more than one parent class.
// Java does not support multiple inheritance with classes to avoid ambiguity (known as the diamond problem). 
// Instead, Java uses interfaces to achieve similar functionality.

// First interface
interface Learner {
    void study();
}

// Second interface
interface Educator {
    void teach();
}

// A class implementing both interfaces (multiple inheritance via interfaces)
class Person implements Learner, Educator {
    public void study() {
        System.out.println("Person is studying.");
    }

    public void teach() {
        System.out.println("Person is teaching.");
    }
}

public class multipleInheritance {
    public static void main(String[] args) {
        Person person = new Person();
        person.study();  // Implements from Learner interface
        person.teach();  // Implements from Educator interface
    }
}
