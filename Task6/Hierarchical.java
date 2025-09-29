//package Task6;

//Hierarchical Inheritance
//In hierarchical inheritance, multiple child classes inherit from a single parent class.

class Animal{
    void eat()
    {
        System.out.println("eating...");
    }
}
class Dog extends Animal{
    void bark()
    {
        System.out.println("Dog Barks-Bow");
    }
}

class Cat extends Animal{
    void meow()
    {
        System.out.println("Cat Meows - Meow");
    }
}
public class Hierarchical {
    public static void main(String[] args) {
        Dog answer = new Dog();
        answer.eat();
        answer.bark(); 

        Cat answer1=new Cat();
        answer1.eat();
        answer1.meow();
    }
  
}
