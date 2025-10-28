package oop2;
//Unversity System
public class Lecturer extends Person{
    private String department;
    private double salary;

    public Lecturer(String name, String ID, String department, double salary) {
        super(name, ID);
        this.department = department;
        this.salary = salary;
    }
    @Override
    public String toString(){
        return super.toString() + ", Department: " + department +
                ", Salary: " + salary;
    }
}
