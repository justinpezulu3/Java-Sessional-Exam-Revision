package Multithreading;

public class PaySlipTask extends Thread{
    private String employee;

    public PaySlipTask(String employee){
        this.employee = employee;
    }
    @Override
    public void run(){
        System.out.println("Generating pay slip " + employee);
        try{
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Payslip generated for " + employee);
    }
}//Payroll System
