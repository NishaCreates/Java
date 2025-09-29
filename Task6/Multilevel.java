
//Multilevel Inheritance

//The class BabyDog extends Dog, and Dog extends Animal.
// This creates a multilevel chain of inheritance: Animal → Dog → BabyDog.

class Animal{
    void eat()
    {
        System.out.println("eating...");
    }
}
class Dog extends Animal{
    void bark()
    {
        System.out.println("barking...");
    }
}
class BabyDog extends Dog{
    void weep()
    {
        System.out.println("Weeping...");
    }
}
public class Multilevel {

    public static void main(String[] args) {
       
        BabyDog BD = new BabyDog();
        BD.weep();
        BD.bark();
        BD.eat();
    }

}
