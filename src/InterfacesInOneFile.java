
public class InterfacesInOneFile {

    public interface Shape {
        double area();
        double perimeter();
    }

    public static class Circle implements Shape {
        private final double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }

        public double getRadius() {
            return radius;
        }
    }

    public static class Square implements Shape {
        private final double side;

        public Square(double side) {
            this.side = side;
        }

        @Override
        public double area() {
            return side * side;
        }

        @Override
        public double perimeter() {
            return 4 * side;
        }

        public double getSide() {
            return side;
        }
    }

    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape square = new Square(4.0);

        System.out.println("Circle -> Area: " + circle.area() + ", Perimeter: " + circle.perimeter());
        System.out.println("Square -> Area: " + square.area() + ", Perimeter: " + square.perimeter());
    }
}