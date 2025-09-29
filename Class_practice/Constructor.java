// public class Constructor {
//     int age;

//     public Constructor()
//     {
//         age=29;
//     }

//     public static void main(String[] args) {
//         Constructor answer = new Constructor();
//         System.out.println(answer.age);
//     }
// }

// public class Constructor{
//     int age;

//     public Constructor(int answer){
//         age=answer;
//     }
//     public static void main(String[] args) {
//         Constructor check=new Constructor(35);
//         System.out.println(check.age);
//     }
// }

public class Constructor{
    String Name;
    int Age;
    float Salary;

    public Constructor(String N,int A,float S){
        Name=N;
        Age=A;
        Salary=S;
    }
    public static void main(String[] args) {
        Constructor answer=new Constructor("Hema",32,40000);
        System.out.println(answer.Name);
        System.out.println(answer.Age);
        System.out.println(answer.Salary);
    }
}
