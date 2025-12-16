import threads.*;
import java.util.concurrent.FutureTask;

public class Main {

    public static void main(String[] args) throws Exception {
        Thread t1 = new ExtendsThread("Thread-EXTENDS");
        t1.start();

        Thread t2 = new Thread(new RunnableThread(), "Thread-RUNNABLE");
        t2.start();

        Thread t3 = LambdaThreadFactory.create("Thread-LAMBDA");
        t3.start();

        FutureTask<String> futureTask =
                new FutureTask<>(new CallableThread());
        Thread t4 = new Thread(futureTask, "Thread-CALLABLE");
        t4.start();

        String result = futureTask.get();
        System.out.println("Результат Callable: " + result);
        System.out.println();

        Thread main = Thread.currentThread();
        System.out.println("Main thread:");
        System.out.println("Ім'я: " + main.getName());
        System.out.println("Пріоритет: " + main.getPriority());
        System.out.println("Група: " + main.getThreadGroup().getName());
    }
}
