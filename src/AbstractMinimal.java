public class AbstractMinimal {
    public static void main(String[] args) {
        Shape s = new Circle(2.5);
        System.out.println("Area: " + s.area());
    }
}

abstract class Shape {
    public abstract double area();
}

class Circle extends Shape {
    private final double r;
    Circle(double r) { this.r = r; }
    @Override
    public double area() { return Math.PI * r * r; }
}