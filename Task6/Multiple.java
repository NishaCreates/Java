//Multiple Inheritance
//interface
//In Java, a class cannot extend more than one class (no multiple inheritance with classes), 
//but it can implement multiple interfaces. 
//This allows a form of multiple inheritance where a class can inherit behavior from multiple sources.

interface Print{
    void Printable();
}
interface Show{
    void Showable();
}
class Multiple implements Print,Show{
    public void Printable()
    {
        System.out.println("Iam Printable");
    }

    public void Showable()
    {
        System.out.println("Iam Showable");
    }
    public static void main(String[] args) {
        Multiple answer = new Multiple();
        answer.Printable();
        answer.Showable();
    }
}

