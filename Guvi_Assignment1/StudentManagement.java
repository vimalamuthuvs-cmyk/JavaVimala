
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class StudentManagement {

    static File students = new File("studentsRecods.txt");
    static int choice;
    static Scanner userInput;

    public static void main(String[] args) {

        userInput = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("         Student Management System");
        System.out.println("==========================================");

        if (!students.exists()) {
            try {
                System.out.println(students.createNewFile());
                System.out.println("Student records are empty. Choice 1 is recommended!");
            } catch (Exception e) {
                System.out.println("Error in file creation: " + e.getMessage());
            }
        }

        do {

            while (true) {

                System.out.println("==========================================");
                System.out.println("1.View All Student Records");
                System.out.println("2.Create Student Records");
                System.out.println("3.Update Student Records");
                System.out.println("4.Delete Student Records");
                System.out.println("5.Search A Student Record");
                System.out.println("0.Exit");
                System.out.println("==========================================");
                System.out.println("Enter your choice:");

                String inputChoice = userInput.nextLine();

                if (!inputChoice.matches("[0-5]")) {
                    System.out.println("Invalid Choice! Enter a number between 0 and 5.");
                    continue;
                }

                choice = Integer.parseInt(inputChoice);
                break;
            }

            try {

                switch (choice) {

                    case 1:
                        viewAllStudents();
                        break;

                    case 2:
                        createStudents();
                        break;

                    case 3:
                        updateStudents();
                        break;

                    case 4:
                        deleteStudents();
                        break;

                    case 5:
                        searchStudent();
                        break;

                    default:
                        System.out.println("Thank you");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error in accessing the file: " + e.getMessage());
            }

        } while (choice >= 1 && choice <= 5);

    }


    // ==========================================
    // SEARCH STUDENT
    // ==========================================

    private static void searchStudent() throws IOException {

        System.out.println("Looking for a student Record");
        System.out.println("Enter Student ID:");

        String inputID = userInput.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(students))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                if (parts[0].trim().equals(inputID)) {

                    displayStudent(parts);
                    return;
                }
            }
        }

        System.out.println("Sorry, student record is not available");
    }


    // ==========================================
    // DISPLAY STUDENT DETAILS
    // ==========================================

    private static void displayStudent(String[] parts) {

        System.out.println(
            "Student ID       : " + parts[0] + "\n" +
            "Student Name     : " + parts[1] + "\n" +
            "Date of Birth    : " + parts[2] + "\n" +
            "City             : " + parts[3] + "\n" +
            "Course           : " + parts[4] + "\n" +
            "Date of Admission: " + parts[5] + "\n" +
            "Contact Number   : " + parts[6]
        );
    }


    // ==========================================
    // DELETE STUDENT
    // ==========================================

    private static void deleteStudents() throws IOException {

        System.out.println("Enter Student ID to delete:");
        String studentID = userInput.nextLine();

        DeleteStudent delete = new DeleteStudent(students, userInput);

        delete.processStudent(studentID);
    }


    // ==========================================
    // UPDATE STUDENT
    // ==========================================

    private static void updateStudents() throws IOException {

        System.out.println("Enter Student ID to update:");
        String studentID = userInput.nextLine();

        UpdateStudent update = new UpdateStudent(students, userInput);

        update.processStudent(studentID);
    }


    // ==========================================
    // VIEW ALL STUDENTS
    // ==========================================

    private static void viewAllStudents() throws IOException {

        System.out.printf("%-12s %-20s %-15s %-20s %-18s %-15s %-15s%n",
                "Student ID", "Student Name", "DOB", "City", "Course",
                "Admission Date", "Contact Number");

        System.out.println("----------------------------------------------------------------------------------------------------------------");

        try (BufferedReader br = new BufferedReader(new FileReader(students))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                System.out.printf("%-12s %-20s %-15s %-20s %-18s %-15s %-15s%n",
                        parts[0],
                        parts[1],
                        parts[2],
                        parts[3],
                        parts[4],
                        parts[5],
                        parts[6]);
            }
        }
    }


    // ==========================================
    // CREATE STUDENT
    // ==========================================

    private static void createStudents() throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(students, true))) {

            System.out.println("Enter Student ID:");
            String id = userInput.nextLine();

            System.out.println("Enter Student Name:");
            String name = userInput.nextLine();

            System.out.println("Enter Date of Birth (yyyy-MM-dd):");
            String dob = userInput.nextLine();

            System.out.println("Enter City:");
            String city = userInput.nextLine();

            System.out.println("Enter Course:");
            String course = userInput.nextLine();

            System.out.println("Enter Date of Admission (yyyy-MM-dd):");
            String admissionDate = userInput.nextLine();

            System.out.println("Enter contact number (10 digits):");
            String mobileNum = userInput.nextLine();

            String stuRecord = id + "," + name + "," + dob + ","
                    + city + "," + course + "," + admissionDate + "," + mobileNum;

            bw.write(stuRecord);
            bw.newLine();

            System.out.println("Student record is created successfully");
        }
    }

}


// ======================================================
// PARENT CLASS
// ======================================================

abstract class StudentFileProcessor {

    protected File students;
    protected Scanner userInput;

    // Constructor

    public StudentFileProcessor(File students, Scanner userInput) {

        this.students = students;
        this.userInput = userInput;
    }


    // Abstract method: Child classes will implement this

    protected abstract String processRecord(String line);


    // Common file processing logic

    public void processStudent(String studentID) throws IOException {

        File tmpFile = new File("tmpFile.txt");

        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(students));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tmpFile))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String eachID = line.split(",", -1)[0].trim();

                if (eachID.equals(studentID)) {

                    found = true;

                    // Calling the child class method
                    line = processRecord(line);

                    // If null, skip writing the record
                    if (line == null) {
                        continue;
                    }
                }

                // Write the record into temporary file
                bw.write(line);
                bw.newLine();
            }
        }

        if (found) {

            Files.move(tmpFile.toPath(), students.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Student record processed successfully");

        } else {

            Files.deleteIfExists(tmpFile.toPath());

            System.out.println("Student record not found");
        }
    }

}


// ======================================================
// CHILD CLASS 1: DELETE STUDENT
// ======================================================

class DeleteStudent extends StudentFileProcessor {

    public DeleteStudent(File students, Scanner userInput) {

        super(students, userInput);
    }


    @Override
    protected String processRecord(String line) {

        System.out.println("Record deleted: " + line);

        return null;
    }
}


// ======================================================
// CHILD CLASS 2: UPDATE STUDENT
// ======================================================

class UpdateStudent extends StudentFileProcessor {

    public UpdateStudent(File students, Scanner userInput) {

        super(students, userInput);
    }


    @Override
    protected String processRecord(String line) {

        String[] parts = line.split(",", -1);

        System.out.println("Existing Student Details:");

        System.out.println(line);


        System.out.println("Enter Student Name:");
        String name = userInput.nextLine();

        System.out.println("Enter Date of Birth (yyyy-MM-dd):");
        String dob = userInput.nextLine();

        System.out.println("Enter City:");
        String city = userInput.nextLine();

        System.out.println("Enter Course:");
        String course = userInput.nextLine();

        System.out.println("Enter Date of Admission (yyyy-MM-dd):");
        String admissionDate = userInput.nextLine();

        System.out.println("Enter Contact Number (10 digits):");
        String mobileNum = userInput.nextLine();


        // Keep the existing Student ID

        String updatedRecord = parts[0] + "," + name + "," + dob + ","
                + city + "," + course + "," + admissionDate + "," + mobileNum;

        System.out.println("Updated Record: " + updatedRecord);

        return updatedRecord;
    }
}
