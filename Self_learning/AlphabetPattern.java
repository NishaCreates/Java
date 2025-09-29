public class AlphabetPattern {
    public static void main(String[] args) {
        
      
      // A
      // B B
      // C C C
      // D D D D
      // E E E E E
      
        // method1
        //  for(char ch='A';ch<='E';ch++){
        //     for(int j=1;j<=(ch-'A'+1);j++){
        //         System.out.print(ch);
        //       }
        //    System.out.println("");
        // }
 
        //method2
        for(int i=0;i<5;i++){
          for(int j=0;j<=i;j++){
            System.out.print((char)('A'+i)+" ");
          }
          System.out.println(" ");
        }
        
    }
}
