// Employee → Manager, Developer, Intern

class Employee {
    String name = "John Doe";
    int salary = 50000;

    void displayEmployeeDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

class Manager extends Employee {
    String department = "IT";

    void displayManagerDetails() {
        System.out.println("Department: " + department);
    }
}

class Developer extends Employee {
    String programmingLanguage = "Java";

    void displayDeveloperDetails() {
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Intern extends Employee {
    int internshipDuration = 6;  

    void displayInternDetails() {
        System.out.println("Internship Duration: " + internshipDuration + " months");
    }
}

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        Developer developer = new Developer();
        Intern intern = new Intern();

        System.out.println("Manager Details:");
        manager.displayEmployeeDetails();
        manager.displayManagerDetails();

        System.out.println("\nDeveloper Details:");
        developer.displayEmployeeDetails();
        developer.displayDeveloperDetails();

        System.out.println("\nIntern Details:");
        intern.displayEmployeeDetails();
        intern.displayInternDetails();
    }
}

