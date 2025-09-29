//Single Inheritance

public class Employee {
    String Name = "Nisha";
    float salary = 40000;
}
class Programmer extends Employee{
    int bonus = 10000;

    public static void main(String[] args) {
        Programmer answer = new Programmer();
        System.out.println(answer.Name);
        System.out.println(answer.salary);
        System.out.println(answer.bonus);
    }

}
