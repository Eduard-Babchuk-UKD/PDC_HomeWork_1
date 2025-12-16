package threads;

public class RunnableThread extends AbstractThreadInfo implements Runnable {

    @Override
    public void run() {
        System.out.println("RunnableThread:");
        printThreadInfo();
    }
}