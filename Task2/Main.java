public class Main {
public static void main(String[] args) {
        //StringBuffer

                // StringBuffer sb = new StringBuffer("Hello ");
                // sb.append("Java");
                // System.out.println(sb);  // Expected output: Hello Java

                // StringBuffer sb=new StringBuffer("Hello ");  
                // sb.insert(1,"Java");//now original string is changed  
                // System.out.println(sb);//prints HJavaello  

                // StringBuffer sb=new StringBuffer("Hello");  
                // sb.replace(1,3,"Java");  
                // System.out.println(sb);//prints HJavalo  

                // StringBuffer sb=new StringBuffer("Hello");  
                // sb.delete(1,3);  
                // System.out.println(sb);//prints Hlo  

                // StringBuffer sb=new StringBuffer("Hello");  
                // sb.reverse();  
                // System.out.println(sb);//prints olleH  

                // StringBuffer sb=new StringBuffer();  
                // System.out.println(sb.capacity());//default 16  
                // sb.append("Hello");  
                // System.out.println(sb.capacity());//now 16  
                // sb.append("java is my favourite language");  
                // System.out.println(sb.capacity());//now (16*2)+2=34 i.e (oldcapacity*2)+2  

                StringBuffer sb=new StringBuffer();  
                System.out.println(sb.capacity());//default 16  
                sb.append("Hello");  
                System.out.println(sb.capacity());//now 16  
                sb.append("java is my favourite language");  
                System.out.println(sb.capacity());//now (16*2)+2=34 i.e (oldcapacity*2)+2  
                sb.ensureCapacity(10);//now no change  
                System.out.println(sb.capacity());//now 34  
                sb.ensureCapacity(50);//now (34*2)+2  
                System.out.println(sb.capacity());//now 70  







        //StringBuilder

      //  setLength()
    //     StringBuilder str = new StringBuilder(" Hi Hello");
    //     System.out.println("Original: " + str.toString()); 
    //     System.out.println("Original length: " + str.length());

    //    str.setLength(15);
    //    System.out.println("New length: " + str.length());        
            }
        }
        
    

