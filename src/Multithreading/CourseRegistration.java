package Multithreading;

public class CourseRegistration {
    public static void main(String[] args){
        Course course = new Course();

        Runnable task = ()->{
           String student = Thread.currentThread().getName();
           course.register(student);
        };
        for (int i = 0; i < 7; i++) {
           new Thread(task, "student" + i).start();
        }
    }
}
