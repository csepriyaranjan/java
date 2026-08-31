public class Square extends Rectangle {
    double side;

    public Square(double side) {
        super(side, side);
        this.side = side;
    }

    public void draw() {
        System.out.println("Drawing a square with side " + side);
    }
}
