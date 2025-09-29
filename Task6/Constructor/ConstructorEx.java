//package Task6.Constructor;

//Constructor name must match the class name, and it cannot have a return type (like void).

//constructor is called when the object is created.

// Default Constructor

//     public class ConstructorEx {
//     int age;

//     public ConstructorEx()
//     {
//         age=29;
//     }

//     public static void main(String[] args) {
//         ConstructorEx answer = new ConstructorEx();
//         System.out.println(answer.age);
//     }
// }

// Parameterable Constructor

public class ConstructorEx{
    int age;

    public ConstructorEx(int answer){
        age=answer;
    }
    public static void main(String[] args) {
        ConstructorEx check=new ConstructorEx(35);
        System.out.println(check.age);
    }
}

// public class ConstructorEx{
//     String Name;
//     int Age;
//     float Salary;

//     public ConstructorEx(String N,int A,float S){
//         Name=N;
//         Age=A;
//         Salary=S;
//     }
//     public static void main(String[] args) {
//         ConstructorEx answer=new ConstructorEx("Hema",32,40000);
//         System.out.println(answer.Name);
//         System.out.println(answer.Age);
//         System.out.println(answer.Salary);
//     }
// }
