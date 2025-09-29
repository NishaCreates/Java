//package Task7.Abstract;
abstract class Animal{
    public abstract void animalSound();//Abstract method - does not have a body

    public void sleep(){
        System.out.println("Zzzz");
    }
}
class Dog extends Animal{
    public void animalSound()
    {
        System.out.println("Bow");
    }
}

class Cat extends Animal{
    public void animalSound()
    {
        System.out.println("Meow");
    }
}

public class AbstractExample {
    public static void main(String[] args) {
        Dog answer = new Dog();
        answer.animalSound();
        answer.sleep();
    }
  
}
