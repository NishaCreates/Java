import java.io.File;

public class Day14 {
    public static void main(String[] args) {
        //File Reading
        // File answer = new File("Nisha1.txt");
        // if(answer.exists()){
        //     System.out.println(answer.getName());
        //     System.out.println(answer.getAbsolutePath());
        //     System.out.println(answer.canWrite());
        //     System.out.println(answer.canRead());
        //     System.out.println(answer.length());//length comes in bytes
        // }
        // else{
        //     System.out.println("File Not Available");
        // }
          
        //File Delete
        File answer = new File("Nisha15");
        if(answer.delete()){
            System.out.println("Deleted");
        }
        else{
            System.out.println("File Not Available");
        }

    }
}
