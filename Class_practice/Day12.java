public class Day12 {
    public static void main(String[] args) {
        
        //2d, multi dimensional Array
        
        // int[][] myNumbers ={ {1,2,3,4,},{5,6,7,8},{9,10,11,12}};
        // System.out.println(myNumbers[0][0]);
        // System.out.println(myNumbers[0][1]);
        // System.out.println(myNumbers[0][2]);
        // System.out.println(myNumbers[0][3]);

        // System.out.println(myNumbers[1][0]);
        // System.out.println(myNumbers[1][1]);
        // System.out.println(myNumbers[1][2]);
        // System.out.println(myNumbers[1][3]);

        // System.out.println(myNumbers[2][0]); 
        // System.out.println(myNumbers[2][1]);
        // System.out.println(myNumbers[2][2]);
        // System.out.println(myNumbers[2][3]);

        int[][] myNumbers = {{1,2,3,4},{5,6,7}};
        for(int[]row:myNumbers){
            for(int i:row){
                System.out.println(i);
            }
        }


    }
}

