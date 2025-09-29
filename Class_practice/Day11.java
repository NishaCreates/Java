public class Day11 {
    public static void main(String[] args) {
        int[] age={10,20,30,40,50,60,70,80,90,100};
        //age[2]=35;
        //System.out.println(age[2]);
        //System.out.println(age[5]);
        //System.out.println(age[9]);
        //System.out.println(age.length);

        // for(int i=0;i<age.length;i++){
        //     System.out.println("Array - "age[i]);
        // }

        //for-each
        //syntax
        // for(datatype variable:arrayname){

        // }

        for(int answer:age){
            System.out.println("Array - "answer);
        }
        

    }
}
