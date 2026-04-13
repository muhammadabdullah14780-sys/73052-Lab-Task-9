
package exe5;//Muhammad Abdullah 73052

class Circle extends Shape {

    private double radius;
//Muhammad Abdullah 73052
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {//Muhammad Abdullah 73052
        return radius;
    }

    public void draw() {
        System.out.println("Drawing Circle:");
        System.out.println("     * * *     ");
        System.out.println("   *       *   ");//Muhammad Abdullah 73052
        System.out.println("  *         *  ");
        System.out.println("   *       *   ");
        System.out.println("     * * *    ");//Muhammad Abdullah 73052
        System.out.println("Radius: " + radius);
    }

    public double calculateArea() {
        return Math.PI * radius * radius;//Muhammad Abdullah 73052
    }
}
