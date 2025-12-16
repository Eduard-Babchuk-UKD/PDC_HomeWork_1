package threads;

import java.util.concurrent.Callable;

public class CallableThread extends AbstractThreadInfo implements Callable<String> {

    @Override
    public String call() {
        System.out.println("CallableThread:");
        printThreadInfo();
        return Thread.currentThread().getName();
    }
}