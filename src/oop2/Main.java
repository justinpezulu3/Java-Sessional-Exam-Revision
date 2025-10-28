package oop2;

public class Main {
    public  static void main(String[] args){

        Circle circle1 = new Circle(12.7);
        Rectangle rect1 = new Rectangle(3.17, 12.3);

        System.out.println("Area of a circle: " + circle1.area() + " cm^2");
        System.out.println("Area of a rectangle: " + rect1.area() + " cm^2");

        Payable[] payables = new Payable[2];

        payables[0] = new Invoice("p100", 3, 12.73);
        payables[1] = new Employee("Justin", 100000);

        for(Payable p : payables){
            System.out.println(p.toString());
            System.out.println("Payment Amount: " + p.getPaymentAmount());
            System.out.println();
        }
    }
}
