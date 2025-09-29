
// Parent class
class Person {
    public void displayInfo() {
        System.out.println("This is a person.");
    }
}

// Child class inheriting from Person class
class Student extends Person {
    public void study() {
        System.out.println("Student is studying.");
    }
}

// Another child class inheriting from Person class
class Teacher extends Person {
    public void teach() {
        System.out.println("Teacher is teaching.");
    }
}


public class SingleInheritance {
    public static void main(String[] args) {

        Student student = new Student();
        Teacher teacher = new Teacher();

        
        student.displayInfo(); // Inherited method from Person class
        student.study();       // Method from Student class

        teacher.displayInfo(); // Inherited method from Person class
        teacher.teach();       // Method from Teacher class
    }
}
