public class Binary{
    public static void main(String[] args) {

       //Binary to decimal
       
        String binaryString = "0111";
        int decimal = Integer.parseInt(binaryString ,2);
        System.out.println("The Binary no. of " + binaryString + " is " + decimal + " in decimal");

        // //decimal to binary

        int decimal1 = 25;
        String binary = Integer.toBinaryString(decimal1);
        System.out.println("The decimal of " + decimal1 + " is " +  binary  + " in binary " );

        //octal to binary

        // String octalString = "157";
        // int decimal = Integer.parseInt(octalString ,8);
        // String binary = Integer.toBinaryString(decimal);
        // System.out.println("The Octal of " + octalString + " is " + binary + " in binary ");

        //Binary to octal

    //    String binaryString = "1101";
    //    int decimal1 = Integer.parseInt(binaryString,2);
    //    String octalString1 = Integer.toOctalString(decimal1) ;
    //    System.out.println("The binary of " +  binaryString + " is " + octalString1 + " in Octal " );

    //Binary to Hexadecimal

    // String binaryString = "1101011110001";
    // int decimal = Integer.parseInt(binaryString,2);
    // String hexString = Integer.toHexString(decimal).toUpperCase();
    // System.out.println(("Tne Binary of " + binaryString + " is " + hexString + " in Hexadecimal "));

    // //Hexadecimal to Binary

    // String hexString1 = "1AFC";
    // int decimal1 = Integer.parseInt(hexString,16);
    // String binary = Integer.toBinaryString(decimal1);
    // System.out.println("The Hexadecimal of " + hexString1 + " is " + binary + " in binary ");



        
    }
    
}
