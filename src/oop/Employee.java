package oop;

public class Employee {
    private String name;
    private String department;
    public static int employeeCount = 0;

    public Employee(String name, String department){
        this.name = name;
        this.department = department;
        employeeCount++;
    }

    public static int getEmployeeCount(){
        return employeeCount;
    }

    //Getters
    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    //Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString(){
        return "Name: " + name + "\n" +
                "Department: " + department;
    }
}
