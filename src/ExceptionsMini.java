public class ExceptionsMini {

    // Проверяемое исключение (checked)
    public static class MyChecked extends Exception {
        public MyChecked(String msg) { super(msg); }
    }

    // Непроверяемое исключение (unchecked)
    public static class MyRuntime extends RuntimeException {
        public MyRuntime(String msg) { super(msg); }
    }

    // Метод, который может выбросить проверяемое исключение
    public static void maybeFailChecked(boolean fail) throws MyChecked {
        if (fail) {
            throw new MyChecked("Произошло проверяемое исключение");
        }
    }

    // Метод, который может выбросить непроверяемое исключение
    public static void maybeFailRuntime(boolean fail) {
        if (fail) {
            throw new MyRuntime("Произошло непроверяемое исключение");
        }
    }

    public static void main(String[] args) {
        // Обработка checked исключения
        try {
            maybeFailChecked(true);
        } catch (MyChecked e) {
            System.out.println("Обработано: " + e.getMessage());
        }

        // Обработка runtime исключения
        try {
            maybeFailRuntime(true);
        } catch (MyRuntime e) {
            System.out.println("Обработано: " + e.getMessage());
        }

        System.out.println("Готово.");
    }
}
