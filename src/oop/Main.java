package oop;

public class Main {
    public static void main(String[] args){

        //Book.java
        Book book1 = new Book("Just Do It", "Justin Pezulu", 12.7);

        book1.displayInfo();
        book1.setPrice(3.12);
        book1.setAuthor("Lisuntulwe");
        book1.setTitle("Ba Lisu");
        System.out.println("\ntoString Display: ");
        System.out.println(book1);
       //Rectangle.java
        Rectangle rect1 = new Rectangle(12.7, 3.12);

        rect1.calculateArea();
        rect1.calculatePerimeter();

        System.out.println("\nDisplay: ");
        System.out.println(rect1);

        Rectangle rect2 = new Rectangle(12.7);

        rect2.calculateArea();
        rect2.calculatePerimeter();

        System.out.println("\nDisplay: ");
        System.out.println(rect2);

        //Student
        Student s1 = new Student("Justin", "22101390", 1.9);
        Student s2 = new Student("Lisuntulwe", "22101391", 4.9);

        System.out.println(s1);
        System.out.println(s2);

        //Employee
        Employee e1 = new Employee("Justin", "IT");
        Employee e2 = new Employee("Pezulu", "HR");
        Employee e3 = new Employee("Lisuntulwe", "Finance");

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        // Show total employees
        System.out.println("\nTotal Employees: " + Employee.getEmployeeCount());



    }
}
