package oop2;

public class UniversitySystem {
    public static void main(String[] args){
        Student student1 = new Student("Justin", "22101391", 4.7, true);
        Lecturer lecturer1 = new Lecturer("Pezulu", "22101390","Bioinformatics",100000);

        System.out.println("Student Details: ");
        System.out.println(student1);
        System.out.println("Lecturer Details: ");
        System.out.println(lecturer1);
    }
}
