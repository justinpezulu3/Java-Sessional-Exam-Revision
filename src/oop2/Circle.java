package oop2;

public class Circle extends Shape {
    private double radius;
     public static final double PI = 3.141592653589793;

     public Circle(double radius){
         this.radius = radius;
     }

    @Override
    public double area() {
        return PI * radius * radius;
    }
}
