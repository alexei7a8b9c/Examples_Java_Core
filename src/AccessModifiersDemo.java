// Демонстрация модификаторов доступа в Java

public class AccessModifiersDemo {

    // public: доступно из любого места
    public int publicField = 1;

    // protected: доступно внутри пакета и в потомках
    protected int protectedField = 2;

    // (package-private) без модификатора доступа: доступно только внутри этого пакета
    int defaultField = 3;

    // private: доступно только внутри этого класса
    private int privateField = 4;

    // Конструкторы
    public AccessModifiersDemo() {}
    protected AccessModifiersDemo(int x) {}
    AccessModifiersDemo(int x, int y) {} // default
    private AccessModifiersDemo(boolean dummy) {}

    // Методы
    public void publicMethod() {}
    protected void protectedMethod() {}
    void defaultMethod() {} // package-private
    private void privateMethod() {}

    // Методы с возвращаемыми значениями и параметрами
    public int echoPublic(int a) { return a; }
    protected String echoProtected(String s) { return s; }
    String echoDefault(String s) { return s; }
    private boolean echoPrivate(boolean b) { return b; }

    // Вложенный класс (static nested class)
    public static class PublicNested {
        public void greet() { System.out.println("Hello from PublicNested"); }
    }

    protected static class ProtectedNested {
        void show() { System.out.println("Inside ProtectedNested"); }
    }

    static class DefaultNested {
        void reveal() { System.out.println("Inside DefaultNested"); }
    }

    private static class PrivateNested {
        void secret() { System.out.println("Inside PrivateNested"); }
    }

    // Вложенный интерфейс
    public interface PublicInterface {
        void doSomething();
    }

    protected interface ProtectedInterface {
        void perform();
    }

    interface DefaultInterface {
        void run();
    }

    private interface PrivateInterface {
        void hide();
    }

    // Демонстрация доступа в рамках одного файла
    public static void main(String[] args) {
        AccessModifiersDemo demo = new AccessModifiersDemo();

        // Доступ к полям
        demo.publicField = 10;
        demo.protectedField = 20;
        demo.defaultField = 30;
        // demo.privateField = 40; // Ошибка: privateField имеет private доступ

        // Вызовы методов
        demo.publicMethod();
        demo.protectedMethod();
        demo.defaultMethod();
        // demo.privateMethod(); // Ошибка: privateMethod недоступен извне

        System.out.println(demo.echoPublic(5));
        System.out.println(demo.echoProtected("Строка 1"));
        System.out.println(demo.echoDefault("Строка 2"));
        // System.out.println(demo.echoPrivate(true)); // Ошибка: private метод недоступен
    }
}