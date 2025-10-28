package Multithreading;

public class TestThread {
    public static void main(String[] args){
        MyThread thread1 = new MyThread();

        Thread t1 = new Thread(new MyRunnableHello());
        Thread t2 = new Thread(new MyRunnableWorld());

        thread1.start();
        t1.start();
        t2.start();
    }
}
