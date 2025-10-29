public class ExceptionsSimple {

    // Проверяемое исключение (checked)
    public static class MyCheckedException extends Exception {
        public MyCheckedException(String msg) { super(msg); }
    }

    // Непроверяемое исключение (unchecked)
    public static class MyUncheckedException extends RuntimeException {
        public MyUncheckedException(String msg) { super(msg); }
    }

    // Метод, который может выбросить проверяемое исключение
    public static void doChecked(boolean trigger) throws MyCheckedException {
        if (trigger) {
            throw new MyCheckedException("Это проверяемое исключение (checked).");
        }
    }

    // Метод, который может выбросить непроверяемое исключение
    public static void doUnchecked(boolean trigger) {
        if (trigger) {
            throw new MyUncheckedException("Это непроверяемое исключение (unchecked).");
        }
    }

    public static void main(String[] args) {
        // Обработка проверяемого исключения
        try {
            doChecked(true);
        } catch (MyCheckedException e) {
            System.out.println("Поймано checked: " + e.getMessage());
        }

        // Обработка непроверяемого исключения
        try {
            doUnchecked(true);
        } catch (MyUncheckedException e) {
            System.out.println("Поймано unchecked: " + e.getMessage());
        }

        System.out.println("Пример завершён.");
    }
}