public class VowelConsonant {
    public static void main(String[] args) {
        
        String input="Welcome";

        int vowelCount = 0;
        int consonantCount = 0;

        String lowerCaseStr=input.toLowerCase();

        for(int i=0;i<lowerCaseStr.length();i++){
            char ch=lowerCaseStr.charAt(i);

          if(Character.isLetter(ch)){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
             vowelCount++;
            }
            else{
                consonantCount++;
            }
          }
        }
        System.out.println("Number of Vowels:"+vowelCount);
        System.out.println("Number of Consonants:"+consonantCount);

        
                // Define the input string directly
                // String input = "Hello, World!";
        
                // // Initialize counters
                // int vowelCount = 0;
                // int consonantCount = 0;
        
                // // Convert the string to lowercase for easier comparison
                // String lowerCaseInput = input.toLowerCase();
        
                // // Loop through each character in the string
                // for (int i = 0; i < lowerCaseInput.length(); i++) {
                //     char ch = lowerCaseInput.charAt(i);
        
                //     // Check if the character is a letter
                //     if (Character.isLetter(ch)) {
                //         // Check if the character is a vowel
                //         if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                //             vowelCount++;
                //         } else {
                //             consonantCount++;
                //         }
                //     }
                // }
        
                // // Print the results
                // System.out.println("Number of vowels: " + vowelCount);
                // System.out.println("Number of consonants: " + consonantCount);
            }
        }
       