public class Day13 {

    //Methods

//without variable without return type

// static void display(){

//     System.out.println("Hi Hello");
// }

//     public static void main(String[] args) {
//         display();
//     }

//with variable without return type

// static void add(int a,int b){
//     int c = a+b;
//     System.out.println(c);
// }
// public static void main(String[] args) {
//     add(50,50);
//     add(10,10);
//     add(40,30);//multiple time calling the method
// }

//Example2 - wv without returntype

// static void numbercheck(int number){
//     if(number%2==0)
//     {
//         System.out.println("Even number");
//     }
//     else{
//         System.out.println("Odd number");
//     }
// }
// public static void main(String[] args) {
//     numbercheck(7);
// }

//without variable with return type

static float add(){
    float a=50;
    float b=30;
    return a+b;
}
public static void main(String[] args) {
    System.out.println(add());
}

//with variable with return type

// static int add(int a,int b){
//     return(a+b);
// }
// public static void main(String[] args) {
//     System.out.println(add(80,30));
// }





}
