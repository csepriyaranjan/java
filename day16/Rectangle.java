public class Rectangle extends Shape {

    double length;
    double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public void draw() {
        System.out.println("Drawing a rectangle with length " + length + " and breadth " + breadth);
    }

    @Override
    public double area(){
        return length * breadth;
    }
}
