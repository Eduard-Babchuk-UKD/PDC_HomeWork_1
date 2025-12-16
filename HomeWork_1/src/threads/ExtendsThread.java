package threads;

public class ExtendsThread extends Thread {

    private final AbstractThreadInfo info = new AbstractThreadInfo() {};

    public ExtendsThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("ExtendsThread:");
        info.printThreadInfo();
    }
}
