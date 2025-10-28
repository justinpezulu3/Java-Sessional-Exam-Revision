package oop;

public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    public Rectangle(double length){
        this.length = length;
        this.width = 1;
    }

    public double calculateArea(){
       return length * width;
    }

    public  double calculatePerimeter(){
        return 2 * (length + width);
    }

    //Getters
    public double getLength(){
        return length;
    }

    public double getWidth(){
        return width;
    }

    //Setters
    public void setLength(double length) {
        this.length = length;
    }

    public void setWidth(double width){
        this.width = width;
    }

    @Override
    public String toString(){
        return "[Rectangle: " + " Length= " + length + " Width= " + width + "\n"+
                " Area = " + calculateArea() + " Rectangle = " + calculatePerimeter();

   }
}
