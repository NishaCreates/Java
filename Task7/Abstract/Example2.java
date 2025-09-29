//package Task7.Abstract;
abstract class sunstar{
    abstract void printInfo();
}
class Employee extends sunstar{
    void printInfo()
    {
        String name = "Avinash";
        int age=21;
        float salary = 222.2F;

        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);

    }
}

public class Example2 {
    public static void main(String[] args) {
        sunstar s = new Employee();
        s.printInfo();
    }
    
}
