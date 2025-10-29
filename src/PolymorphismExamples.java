public class PolymorphismExamples {

    // 1) Перегрузка методов (compile-time polymorphism)
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    // 2) Переопределение методов (runtime polymorphism)
    static class Animal {
        void speak() {
            System.out.println("Some sound");
        }
    }

    static class Dog extends Animal {
        @Override
        void speak() {
            System.out.println("Bark");
        }
    }

    static class Cat extends Animal {
        @Override
        void speak() {
            System.out.println("Meow");
        }
    }

    // 3) Полиморфизм через интерфейсы (upcasting + polymorphic behavior)
    interface Drawable {
        void draw();
    }

    static class Circle implements Drawable {
        public void draw() {
            System.out.println("Drawing a circle");
        }
    }

    static class Square implements Drawable {
        public void draw() {
            System.out.println("Drawing a square");
        }
    }

    public static void main(String[] args) {
        // 1) Перегрузка
        Calculator calc = new Calculator();
        System.out.println("add int 2,3 = " + calc.add(2, 3));           // 5
        System.out.println("add int 1,2,3 = " + calc.add(1, 2, 3));       // 6
        System.out.println("add double 1.5, 2.5 = " + calc.add(1.5, 2.5)); // 4.0

        // 2) Переопределение (динамическое связывание)
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.speak(); // Bark
        a2.speak(); // Meow

        // 3) Полиморфизм через интерфейсы
        Drawable d1 = new Circle();
        Drawable d2 = new Square();
        d1.draw(); // Drawing a circle
        d2.draw(); // Drawing a square

        // Доп. пример: коллекции с полиморфным поведением
        Drawable[] shapes = { new Circle(), new Square(), new Circle() };
        for (Drawable d : shapes) {
            d.draw();
        }
    }
}