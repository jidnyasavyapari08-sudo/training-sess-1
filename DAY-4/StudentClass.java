public class StudentClass {
    public static void main(String[] args) {
        Student firstStudent = new Student();
        firstStudent.name = "Jizz";
        firstStudent.rollNumber = 65;
        firstStudent.branch = "Computer engineering";

        Student secondStudent = new Student();
        secondStudent.name = "Pragya";
        secondStudent.rollNumber = 68;
        secondStudent.branch = "Electronic";

        firstStudent.displayDetails();
        secondStudent.displayDetails();
    }
}

class Student {
    String name;
    int rollNumber;
    String branch;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println();
    }
}
