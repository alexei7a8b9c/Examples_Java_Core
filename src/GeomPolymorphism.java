public class GeomPolymorphism {

    // 1) Перегрузка методов: площадь разных примитивов в одном классе
    static class AreaCalculator {
        // площадь квадрата
        double area(double side) {
            return side * side;
        }

        // площадь прямоугольника
        double area(double width, double height) {
            return width * height;
        }

        // площадь круга
        double area(double radius, boolean isCircle) {
            // флаг isCircle нужен, чтобы отличать от прямоугольника/квадрата
            if (isCircle) {
                return Math.PI * radius * radius;
            }
            // дефолтное поведение: вернуть 0 (незащищённый путь)
            return 0;
        }
    }

    // 2) Переопределение методов (runtime polymorphism)
    static class Shape {
        double area() {
            return 0;
        }
    }

    static class Triangle extends Shape {
        double base;
        double height;

        Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        double area() {
            return 0.5 * base * height;
        }
    }

    static class Circle extends Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    // 3) Полиморфизм через интерфейсы (upcasting + polymorphic behavior)
    interface Drawable {
        void draw();
        double area();
    }

    static class CircleImpl implements Drawable {
        double radius;
        CircleImpl(double radius) { this.radius = radius; }
        public void draw() {
            System.out.println("Circle with radius " + radius);
        }
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    static class EquilateralTriangle implements Drawable {
        double side;
        EquilateralTriangle(double side) { this.side = side; }
        public void draw() {
            System.out.println("Equilateral triangle with side " + side);
        }
        public double area() {
            // area = (sqrt(3)/4) * a^2
            return (Math.sqrt(3) / 4) * side * side;
        }
    }

    public static void main(String[] args) {
        // 1) Перегрузка: вызов в зависимости от сигнатуры
        AreaCalculator ac = new AreaCalculator();
        System.out.println("Area square (5): " + ac.area(5)); // 25.0
        System.out.println("Area rectangle (4,6): " + ac.area(4, 6)); // 24.0
        System.out.println("Area circle (3, isCircle): " + ac.area(3, true)); // ~28.274333882308138

        // 2) Переопределение (dynamic dispatch)
        Shape s1 = new Triangle(3, 4);
        Shape s2 = new Circle(2.5);
        System.out.println("Triangle area: " + s1.area()); // 6.0
        System.out.println("Circle area: " + s2.area());   // ~19.634954084936208

        // 3) Интерфейсный полиморфизм
        Drawable d1 = new CircleImpl(1.75);
        Drawable d2 = new EquilateralTriangle(2.0);

        d1.draw(); // Circle with radius 1.75
        d2.draw(); // Equilateral triangle with side 2.0

        System.out.println("Circle area via Drawable: " + d1.area());
        System.out.println("Equilateral triangle area via Drawable: " + d2.area());

        // Коллекция полиморфных объектов
        Drawable[] shapes = { new CircleImpl(2.0), new EquilateralTriangle(3.0) };
        for (Drawable d : shapes) {
            d.draw();
            System.out.println(" -> area = " + d.area());
        }
    }
}
