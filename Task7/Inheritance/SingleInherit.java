//Example: Employee and Manager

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

public class SingleInherit {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.displayEmployeeDetails();
        manager.displayManagerDetails();
    }
}

