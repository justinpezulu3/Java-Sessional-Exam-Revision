package oop2;

public class Employee implements Payable {
    private String name;
    private double salary;

    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public String toString(){
        return "[ Name: " + name + ", Salary: " + salary + "]";
    }
}
