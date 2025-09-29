public class tempConvertor {
    public static void main(String[] args) {
        
        //Celsius to Farenheit
        
        float celsius = 38;
        float farenheit = (celsius*9/5)+32;
        System.out.println("Temperature in celsius is : "+celsius);
        System.out.println("Temperature in farenheit is : "+farenheit);

        //Farenheit to Celsius

        float farenheit1 = 77;
        float celsius1 = (farenheit - 32)*5/9;
        System.out.println("Temperature in farenheit is : "+farenheit1);
        System.out.println("Temperature in celsius is : "+celsius1);
    }
}
