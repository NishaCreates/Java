import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Day9 {
    public static void main(String[] args) {

        //File Creation

        // try{
        //     File answer = new File("Nisha.txt");
        //     if(answer.createNewFile()){
        //         System.out.println("File Created");
        //     }
        //     else{
        //         System.out.println("File Already Exist");
        //     }
        // }
        // catch(Exception e){
        //     System.out.println("Error");
       // }

       //File Writing

       try{
        FileWriter content = new FileWriter("Nisha15");
        content.write("Hi I'm Nisha.Welcomes you all");
        content.close();
       }
       catch(IOException e){
        System.out.println("Error");

       }
    }
}
