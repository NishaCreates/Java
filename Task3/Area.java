//package Task3;

public class Area {
    public static void main(String[] args) {

        //Area of Rhombus

        float d1=5;
        float d2=7;
        float areaR = (d1*d2)/2;
        System.out.println("The area of Rhombus is: " + areaR);

        //Area of Pentagon
        double side = 9;
        double areaP = (1.0 / 4.0) * Math.sqrt(5 * (5 + 2 * Math.sqrt(5))) * Math.pow(side, 2);
        System.out.println("The area of Pentagon is: " + areaP);

        //Area of Hexagon
        double side1=7;
        double areaH = 3*Math.sqrt(3)/2 *Math.pow(side1,2);
        System.out.println("The area of Hexagon is: " + areaH);

         //Area of octagon
        double side2 = 6;
        double area = 2 * (1 + Math.sqrt(2)) * Math.pow(side2, 2);
        System.out.println("The area of the octagon is: " + area);

       //Area of Heptagon
       double side3=8;
       double areahep=(7.0/4.0)* Math.pow(side3,2)*(1/Math.tan(Math.toRadians(180.0/7)));
       System.out.println("The area of the Heptagon is: " + areahep);
    
       
  
        
    }
}
