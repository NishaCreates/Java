
//Example: Employee → Manager → TeamLeader

class Employee {
    String name = "Harish";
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
class TeamLeader extends Manager {
    int teamSize = 10;

    void displayTeamLeaderDetails() {
        System.out.println("Team Size: " + teamSize);
    }
}
public class MultilevelInherit {
    public static void main(String[] args) {
       TeamLeader teamLeader = new TeamLeader();
        
        teamLeader.displayEmployeeDetails();
        
        teamLeader.displayManagerDetails();
        
        teamLeader.displayTeamLeaderDetails();
    }
}

