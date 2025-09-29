public class Volume {
    public static void main(String[] args) {

        //Volume of Sphere 4/3πr3
        double radius1=5;
        double volumeS = (4.0/3.0)*Math.PI*Math.pow(radius1,3);
        System.out.println("The Volume of Sphere is : "+volumeS);

        //Volume of Hemisphere 2πr3/3
         double radius2=5;
         double volumeHemi = (2.0/3.0)*Math.PI*Math.pow(radius2,3);
         System.out.println("The Volume of HemiSphere is : "+volumeHemi);

         //Volume of Cone πr2h/3
         double radius3 = 6;
         double height = 8;
         double volumeCone = (Math.PI) * Math.pow(radius3,2) * height/3.0;
         System.out.println("The Volume of Cone is : "+volumeCone);

         //Volume of Cuboid
         float length = 4;
         float breadth = 5;
         float height1 = 6;
         double cuboid = (length*breadth*height1);
         System.out.println("The Volume of Cuboid is : "+cuboid);

}
}
