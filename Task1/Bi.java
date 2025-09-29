// public public class Numberconversion {
//     public static void main(String[] args) {
//         // Predefined binary number as a string
//         String binary = "1011";  // Example binary number

//         // Convert binary to decimal
//         int decimal = binaryToDecimal(binary);

//         // Output the result
//         System.out.printf("Binary %s is equal to decimal %d%n", binary, decimal);
//     }

//     // Method to convert binary string to decimal
//     public static int Numberconversion(String binary) {
//         int decimal = 0;
//         int length = binary.length();

//         // Iterate over each bit of the binary string
//         for (int i = 0; i < length; i++) {
//             // Get the bit value (0 or 1)
//             char bit = binary.charAt(length - 1 - i);

//             // If the bit is '1', add the corresponding value to the decimal
//             if (bit == '1') {
//                 decimal += (1 << i);  // Use bitwise shift to calculate power of 2
//             }
//         }
//         return decimal;
//     }
// } 

    

