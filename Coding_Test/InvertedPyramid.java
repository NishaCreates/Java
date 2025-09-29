public class InvertedPyramid {
    public static void main(String[] args) {

    //    *********
    //     *******
    //      *****
    //       ***
    //        *

        int i,j,row=5;
        for(i=row;i>=0;i--){
            for(j=0;j<=row-i;j++){
                System.out.print(" ");
            }
            for(j=0;j<(2*i-1);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
