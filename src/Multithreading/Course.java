package Multithreading;
//CourseRegistration
public class Course {
    private int seats = 3;

    public synchronized void register(String studentName){
        if (seats > 0) {
            System.out.println(studentName + " registered successfully!");
            seats--;
        }else{
            System.out.println(studentName + " could not register. No seats left!");
        }
    }
}
