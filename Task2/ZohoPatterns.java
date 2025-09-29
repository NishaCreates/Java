public class ZohoPatterns {
    public static void main(String[] args) {
        //1 6 11 16 21
        //2 7 12 17 22
        //3 8 13 18 23
        //4 9 14 19 24
        //5 10 15 20 25

        //     for(int row=0;row<5;row++){
        //     for(int col=0;col<5;col++){
        //         System.out.print((row+1) + col*5+"\t");
        //     }
        //     System.out.println();
        // }

        // 1 8 15 22 29 36 43
        // 2 9 16 23 30 37 44
        // 3 10 17 24 31 38 45
        // 4 11 18 25 32 39 46
        // 5 12 19 26 33 40 47
        // 6 13 20 27 34 41 48
        // 7 14 21 28 35 42 49

        // for(int row=0;row<7;row++){
        //     for(int col=0;col<7;col++){
        //         System.out.print((row+1) + col*7+"\t");
        //     }
        //     System.out.println();
        // }

    //           1
    //          2 6
    //        3  7  10
    //      4  8  11  13
    //    5  9  12  14  15

        // int n = 5; 
        // int num = 1;

       
        // for (int i = 1; i <= n; i++) {
           
        //     for (int j = i; j < n; j++) {
        //         System.out.print("  "); 
        //     }

            
        //     int temp = num;
        //     for (int j = 1; j <= i; j++) {
        //         System.out.print(temp); 
        //         System.out.print("   ");
        //         temp += n - j;
        //     }

        //     num++;
        //     System.out.println();
        // }

                //               1
                //             2  8
                //            3  9  14
                //          4  10  15  19
                //        5  11  16  20  23
                //      6  12  17  21  24  26
                //    7  13  18  22  25  27  28

                
        int n = 7; 
        int num = 1;

       
        for (int i = 1; i <= n; i++) {
           
            for (int j = i; j < n; j++) {
                System.out.print("  "); 
            }

            
            int temp = num;
            for (int j = 1; j <= i; j++) {
                System.out.print(temp); 
                System.out.print("   ");
                temp += n - j;
            }

            num++;
            System.out.println();
        }


    }   
}
    

    

