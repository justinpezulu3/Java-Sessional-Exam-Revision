package Multithreading;

public class PayrollSystem {
    public static void main(String[] args){
        Thread t1 = new PaySlipTask("Justin");
        Thread t2 = new PaySlipTask("Pezulu");
        Thread t3 = new PaySlipTask("Lisuntulwe");

        t1.start();
        t2.start();
        t3.start();

        try{
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(" All payslips generated!");

    }
}
