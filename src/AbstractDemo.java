public class AbstractDemo {
    public static void main(String[] args) {
        Shape c = new Circle("Красный", 5);
        Shape r = new Rectangle("Синий", 4, 6);

        c.printColor();      // Color: Красный
        r.printColor();      // Color: Синий

        System.out.println("Circle area: " + c.area());
        System.out.println("Rectangle area: " + r.area());

        Animal dog = new Dog("Пес");
        Animal cat = new Cat("Кот");

        dog.speak(); // Пес говорит: Гав!
        cat.speak(); // Кот говорит: Мяу!

        Employee dev = new Developer("E01", "Иван", 50, 160);
        dev.printInfo(); // здесь выводится базовая информация и зарплата
    }
}



/* -------------- Абстрактный класс Shape и подклассы Circle, Rectangle -------------- */



abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    // Абстрактный метод — реализуется в подклассах
    public abstract double area();

    // Обычный метод с реализацией
    public void printColor() {
        System.out.println("Color: " + color);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

/* -------------- Абстрактный класс Animal и подклассы Dog, Cat -------------- */

abstract class Animal {
    private final String name;

    protected Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Абстрактный метод без реализации
    public abstract void speak();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println(getName() + " говорит: Гав!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println(getName() + " говорит: Мяу!");
    }
}

/* -------------- Абстрактный класс Employee и подкласс Developer -------------- */

abstract class Employee {
    private final String id;
    private final String name;

    protected Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    // Частично реализованный метод
    public void printInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    // Абстрактный метод — реализуется в подклассах
    public abstract double computeSalary();
}

class Developer extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public Developer(String id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double computeSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Role: Developer, Salary: " + computeSalary());
    }
}