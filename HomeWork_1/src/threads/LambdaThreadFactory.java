package threads;

public class LambdaThreadFactory {

    public static Thread create(String name) {
        return new Thread(() -> {
            Thread t = Thread.currentThread();
            System.out.println("LambdaThread:");
            System.out.println("Ім'я: " + t.getName());
            System.out.println("Пріоритет: " + t.getPriority());
            System.out.println("Група: " + t.getThreadGroup().getName());
            System.out.println();
        }, name);
    }
}