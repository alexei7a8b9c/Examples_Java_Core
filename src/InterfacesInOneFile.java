// Пример: интерфейс Shape и класс Circle в одном файле

public class InterfacesInOneFile {

    // 1. Объявление интерфейса внутри файла (можно сделать его public, если файл назван по имени интерфейса)
    public interface Shape {
        double area();
        double perimeter();
    }

    // 2. Реализация интерфейса в одном классе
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

        // Удобный геттер для примеров использования
        public double getRadius() {
            return radius;
        }
    }

    // Пример использования в main
    public static void main(String[] args) {
        Shape shape = new Circle(5.0);
        System.out.println("Radius: " + ((Circle) shape).getRadius());
        System.out.println("Area: " + shape.area());
        System.out.println("Perimeter: " + shape.perimeter());
    }
}
