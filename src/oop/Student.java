package oop;

public class Student {
    private String name;
    private String ID;
    private double GPA;

    public Student(String name, String ID, double GPA){
        this.name = name;
        this.ID = ID;
        this.GPA = GPA;
    }

    //Getters
    public String getName(){
        return name;
    }

    public String getID() {
        return ID;
    }

    public double getGPA() {
        return GPA;
    }

    //Setters

    public void setName(String name) {
        this.name = name;
    }


    public void setID(String ID) {
        this.ID = ID;
    }

    public void setGPA(double GPA){
        this.GPA = GPA;
    }

    public boolean hasPassed(){
        return GPA >= 2.0;
    }

    @Override
    public String toString(){
      String passStatus;
        if(hasPassed()){
            passStatus = "Congratulations";
        }else{
            passStatus = "Tough luck!";
        }
        return "Name: " + name + "\n" +
                "ID: " + ID + "\n" +
                "GPA: " + GPA + "\n" +
               "Passed? " + passStatus ;
        //OR Ternary operator
               //"Passed? " + (hasPassed() ? "Yes" : "No");
    }
}
