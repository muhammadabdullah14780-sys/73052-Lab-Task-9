
package exe5;//Muhammad Abdullah 73052

public class Exe5{

 public static void main(String[] args) {//Muhammad Abdullah 73052

        Circle circle = new Circle(5.0);
        System.out.println("===CIRCLE===");//Muhammad Abdullah 73052
        circle.draw();
        System.out.printf("Area of Circle     : %.2f sq units%n%n",//Muhammad Abdullah 73052
                           circle.calculateArea());

        System.out.println("--------------------------------------------");//Muhammad Abdullah 73052

        // Cylinder object
        Cylinder cylinder = new Cylinder(5.0, 10.0);//Muhammad Abdullah 73052
        System.out.println("===CYLINDER===");
        cylinder.draw();
        System.out.printf("Total Surface Area : %.2f sq units%n",
                           cylinder.calculateArea());//Muhammad Abdullah 73052
    }
}
