public class Bitwise1 {
    public static void main(String[] args) {

        //Bitwise AND

        // int a = 4;  // Binary: 0101
        // int b = 2;  // Binary: 0011
        // int result = a & b;  // Perform bitwise AND

        // System.out.println("Result of 5 & 3: " + result); 

        //Bitwise OR

        // int a = 7;  // Binary: 0101
        // int b = 2;  // Binary: 0011
        // int result = a | b;  // Perform bitwise OR

        // System.out.println("Result of 7 | 2: " + result);

        //Bitwise XOR(if bits are different result is 1)

        // int a = 5;  // Binary: 0101
        // int b = 3;  // Binary: 0011
        // int result = a ^ b;  // Perform bitwise XOR

        // System.out.println("Result of 5 ^ 3: " + result);

        //Bitwise NOT

        int a = 8;  // Binary: 00000000 00000000 00000000 00000101
        int result = ~a;  // Perform bitwise NOT

        System.out.println("Result of ~8: " + result);
        
        //Left Shift

        // int number = 3;  // 3 in binary: 00000011
        // int result = number << 2;  // Left shift by 2 bits

        // System.out.println("Original number: " + number);
        // System.out.println("After left shift by 2: " + result);
    }
}
    
