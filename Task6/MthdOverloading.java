//package Task6;
//Multiple methods having same name with different parameters

public class MthdOverloading {
//         static int add(int a,int b){
//         return a+b;
//     }
//     static float add(float a,float b){
//         return a+b;
//     }
//     public static void main(String[]args){
//         int answer1=add(10,10);
//         float answer2=add(100,400);
//         System.out.println(answer1);
//         System.out.println(answer2);

//     }

// static int plusMethodInt(int x,int y){
//     return x+y;
// }
// static double plusMethodDouble(double x,double y){
//     return x + y;
// }

// public static void main(String[] args) {
//     int myNum1 = plusMethodInt(8,5);
//     double myNum2 = plusMethodDouble(4.3, 6.26);
//     System.out.println("int:"+myNum1);
//     System.out.println("double:"+myNum2);

// }

private static void display(int a){
    System.out.println("Got Integer data");
}

private static void display(String a){
    System.out.println("Got String data");
}

public static void main(String[] args) {
    display(1);
    display("Hello");
}


}
