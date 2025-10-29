// AbstractExamples.java
public class AbstractExamples {
    public static void main(String[] args) {
        Shape circle = new Circle(3.0);
        Shape rectangle = new Rectangle(4.0, 5.0);

        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());

        // Вызов общего поведения
        circle.describe();
        rectangle.describe();
    }
}

// -------------- Абстрактный класс и подклассы --------------

abstract class Shape {
    // Абстрактный метод: реализации в подклассах
    public abstract double area();

    // Обычный метод с реализацией (помогает демонстрировать общее поведение)
    public void describe() {
        System.out.println("Это фигура типа: " + this.getClass().getSimpleName());
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}