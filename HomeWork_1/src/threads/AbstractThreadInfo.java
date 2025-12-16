package threads;

public abstract class AbstractThreadInfo {

    protected void printThreadInfo() {
        Thread t = Thread.currentThread();
        System.out.println("Ім'я: " + t.getName());
        System.out.println("Пріоритет: " + t.getPriority());
        System.out.println("Група: " + t.getThreadGroup().getName());
        System.out.println();
    }
}