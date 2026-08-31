public class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing a circle with radius " + radius);
    }

    @Override
    public double area(){
        return Math.PI * radius * radius;
    }
}
