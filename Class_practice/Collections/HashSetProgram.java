import java.util.HashSet;
public class HashSetProgram {
    public static void main(String[] args) {
        // HashSet<String> colors=new HashSet<String>();

        // colors.add("Orange");
        // colors.add("Red");

        // for(String i:colors){
        //     System.out.println(i);
        // }

        //System.out.println(colors.remove("Red"));

        //colors.clear();

        //System.out.println(colors);
        //System.out.println(colors.size());

        // System.out.println(colors.contains("Orange"));

        HashSet<Integer> number=new HashSet<Integer>();
        number.add(1);
        number.add(2);
        number.add(3);
        number.add(4);
        number.add(6);
        number.add(7);

        for(int i=1;i<=10;i++)
            if(number.contains(i)){
             System.out.println(i+" - Number is Pressed");
            }
        else {
            System.out.println(i+" - Number is not Pressed");
        }

    }
}
