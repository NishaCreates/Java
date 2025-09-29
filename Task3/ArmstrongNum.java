public class ArmstrongNum {
    public static void main(String[] args) {
        int num=153;

        int originalNum=num;
        int result=0;
        int numberofDigits = String.valueOf(num).length();

        while(num!=0){
            int digits=num%10;
            result += Math.pow(digits,numberofDigits);
            num/=10;
        }
        if (result == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }
    }
}
