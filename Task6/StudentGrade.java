//Student Grade System using Access modifiers

    class Student {
    public String studentName;
    private int studentId;
    protected char grade;
    double percentage; //default

    public Student(String name, int id, double percentage) {
        this.studentName = name;
        this.studentId = id;
        this.percentage = percentage;
        this.grade = calculateGrade(percentage);
    }

    public void displayDetails() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + getStudentId());  // Access private method to get student ID
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
    }

    private int getStudentId() {
        return studentId;
    }

    // Protected method to calculate grade (accessible to subclasses or same package)
    protected char calculateGrade(double percentage) {
        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}

public class StudentGrade {
    public static void main(String[] args) {
       
        Student student1 = new Student("Alice", 101, 88.5);

        student1.displayDetails();

        System.out.println("Accessing public name: " + student1.studentName);
        System.out.println("Accessing protected grade: " + student1.grade);
        System.out.println("Accessing package-private percentage: " + student1.percentage); 
    }
}

