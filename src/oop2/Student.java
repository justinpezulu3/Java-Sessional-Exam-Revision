package oop2;
//University System
public class Student extends Person {
    private double GPA;
    private boolean isEnrolled;

    public Student(String name, String ID, double GPA, boolean isEnrolled) {
        super(name, ID);
        this.GPA = GPA;
        this.isEnrolled = isEnrolled;
    }

    @Override
    public String toString(){
        return super.toString() + ", GPA: " + GPA +
                ", isEnrolled?: " + (isEnrolled ? "Yes" : "No");
    }
}
