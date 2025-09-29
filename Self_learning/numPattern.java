public class numPattern {
    public static void main(String[] args) {
        
       // 1
       // 1 2
       // 1 2 3
       // 1 2 3 4
       // 1 2 3 4 5

        //  for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println("");
        // }

        // 1 2 3 4 5
        // 1 2 3 4 
        // 1 2 3
        // 1 2
        // 1
       
        //     for(int i=5;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

// 1
// 2 3
// 4 5 6
// 7 8 9 10
int number=1;
for(int i=1;i<=4;i++){
    for(int j=1;j<=i;j++){
        System.out.print(number + " ");
        ++number;
    }
    System.out.println();
}

    }
}
