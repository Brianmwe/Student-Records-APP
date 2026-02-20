import java.util.Scanner;

// StudentRecord class
class StudentRecord {

    // Fields
    String studentID;
    String name;
    String course;

    // Constructor
    StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // Method to display details
    void displayInfo() {
        System.out.println("\nStudent Details:");
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
}


// Main class
public class StudentApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // User input
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        // Create object
        StudentRecord student =
                new StudentRecord(id, name, course);

        // Display information
        student.displayInfo();

        input.close();
    }
}