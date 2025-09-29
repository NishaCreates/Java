public class GradeCalculator {
public static void main(String[] args) {
    
    int score=90;
    char grade;

    if(score>=90){
        grade='A';
    }
    else if(score>=90){
        grade='B';
    }
    else if(score>=80){
        grade='C';
    }
    else if(score>=70){
        grade='D';
    }
    else if(score>=35){
        grade='E';
    }
    else{
        grade='F';
    }
    System.out.println("Your score is : "+score);
    System.out.println("Your grade is : "+grade);
}
    
}