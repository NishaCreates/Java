//package Collections;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {
    public static void main(String[] args) {

        //String

        // ArrayList<String> answer = new ArrayList<String>();
        // answer.add("HTML");
        // answer.add("CSS");
        // answer.add("JavaScript");
        // answer.add("BootStrap");

        // answer.add(0,"Front End");

        // System.out.println(answer);
        // System.out.println(answer.get(0));

        // answer.set(0,"Full Stack");
        // System.out.println(answer);

        // answer.remove(0);
        // System.out.println(answer);

        // answer.clear();
        // System.out.println(answer);

        // for(int i=0;i<answer.size();i++){
        //     System.out.println(answer.get(i));
        // }

        // for(String i:answer){
        //     System.out.println(i);
        // }

        //Integer

        //  ArrayList<Integer> answer = new ArrayList<Integer>();
        // answer.add(1);
        // answer.add(2);
        // answer.add(3);
        // answer.add(4);
       
        // System.out.println(answer);

         ArrayList<String> answer = new ArrayList<String>();
        answer.add("HTML");
        answer.add("CSS");
        answer.add("JavaScript");
        answer.add("BootStrap");

        Collections.sort(answer);
        for(String i:answer){
            System.out.println(i);
        }


    }
}
