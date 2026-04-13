
package exe5;//Muhammad Abdullah 73052
class Cylinder extends Shape {
    private double radius;
    private double height;//Muhammad Abdullah 73052
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;//Muhammad Abdullah 73052
    }
    public double getRadius() { return radius; }//Muhammad Abdullah 73052
    public double getHeight() { return height; }

    public void draw() {//Muhammad Abdullah 73052
        System.out.println("Drawing Cylinder:");
        System.out.println("    _______  ");
        System.out.println("   /       \\   ");
        System.out.println("  |         |  ");//Muhammad Abdullah 73052
        System.out.println("  |         |  ");
        System.out.println("  |         |  ");//Muhammad Abdullah 73052
        System.out.println("   \\_______/   ");
        System.out.println("Radius: " + radius + ", Height: " + height);
    }
    public double calculateArea() {//Muhammad Abdullah 73052
        return 2 * Math.PI * radius * (radius + height);
    }
}
