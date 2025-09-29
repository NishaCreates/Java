import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReadFile {
    
     public static void main(String[] args) {
        try{
            File myObj = new File("filename.txt");
            if(myObj.createNewFile())
            {
             System.out.println("File Created :"+myObj.getName());
             FileWriter content1 = new FileWriter(myObj);
             content1.write("Hi Welcomes all");
             content1.close();
            }
            else{
                System.out.println("File Already exists");
            }
            Scanner myReader = new Scanner(myObj);
            while(myReader.hasNextLine()){
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        }
        catch(IOException e){
            System.out.println("An error occured");
        }
    }
}
