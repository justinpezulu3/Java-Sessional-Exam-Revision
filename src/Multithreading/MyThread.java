package Multithreading;

public class MyThread extends Thread {
    @Override
    public void run(){
        for (int i = 1; i <= 5 ; i++) {
            System.out.println("Number: " + i);
            try{
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
