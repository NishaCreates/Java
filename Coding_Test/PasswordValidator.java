public class PasswordValidator {
    public static void main(String[] args) {
        
        String[] passwords={
            "Passw0rd!",     
            "password123",   
            "P@ssw0rd",     
            "P@ss",          
            "P@SSWORD123456"
        };
        int minLength=8;

        for (String password : passwords) {
            boolean isValid = true;
            boolean hasUppercase = false;
            boolean hasLowercase = false;
            boolean hasDigit = false;
            boolean hasSpecialChar = false;

            if(password.length()<minLength){
                isValid=false;
            }
            else{
                for(char c:password.toCharArray()){
                 if(Character.isUpperCase(c)){
                   hasUppercase=true;
                 }
                 if(Character.isLowerCase(c)){
                    hasLowercase=true;
                 }
                 if(Character.isLowerCase(c)){
                    hasDigit=true;
                 }
                 if(Character.isLowerCase(c)){
                    hasSpecialChar=true;
                 }

                }
                if(!(hasUppercase)&&(hasLowercase)&&(hasDigit)&&(hasSpecialChar)){
                    isValid=false;
                }
                }
                System.out.println("Password: \"" + password + "\" - " + (isValid ? "Valid" : "Invalid"));
    }
}
}
