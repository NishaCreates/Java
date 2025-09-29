import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class topic_files {
    public static void main(String[] args) {
        
        //File Creation

    //     try{
    //         File answer = new File("Nisha.txt");
    //         if(answer.createNewFile()){
    //             System.out.println("File Created");
    //         }
    //         else{
    //             System.out.println("File Already Exist");
    //         }
    //     }
    //     catch(Exception e){
    //         System.out.println("Error");
    //    }

       //File Writing

    //    try{
    //     FileWriter content = new FileWriter("Nisha.txt");
    //     content.write("Hi I'm Nisha.Welcomes you all");
    //     content.close();
    //    }
    //    catch(IOException e){
    //     System.out.println("Error");

    //    }

       //File Reading
        File answer = new File("Nisha.txt");
        if(answer.exists()){
            System.out.println(answer.getName());
            System.out.println(answer.getAbsolutePath());
            System.out.println(answer.canWrite());
            System.out.println(answer.canRead());
            System.out.println(answer.length());//length comes in bytes
        }
        else{
            System.out.println("File Not Available");
        }
          
        //File Delete
        // File answer = new File("Nisha15");
        // if(answer.delete()){
        //     System.out.println("Deleted");
        // }
        // else{
        //     System.out.println("File Not Available");
        // }

    }
    }

