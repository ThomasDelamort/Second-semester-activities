import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.io.*;
 
class Student_Records {
    ArrayList<String> Students = new ArrayList<>();
    ArrayList<Integer> GradeLevel = new ArrayList<>();
    ArrayList<Integer> IDnum = new ArrayList<>();
}
public class ACT4FileHandling {
    static Student_Records records = new Student_Records();
    static Scanner sc = new Scanner (System.in);
    static File file = new File("ACT4FileHandling.txt");
    static String filename = "ACT4FileHandling.txt";
    public static void main (String[] args) throws IOException {
    int choice;
        do {
            System.out.println("===== STUDENT RECORDS MANAGER =====");
            System.out.println("1. Create Initial Student Records");
            System.out.println("2. Add New Student Record");
            System.out.println("3. Display All Student Records");
            System.out.println("4. Count Total Number of Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
        try {
            choice = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please try again.");
            System.out.println();
            sc.nextLine();
            choice = 0;
            continue;
        }
        if (choice > 6) {
            System.out.println("Invalid input! Input integers 1-5 only.");
            System.out.println();
            continue;
        } else {
                switch (choice) {
                    case 1:
                        CreateInitialStudentRecord();
                        break;
                    case 2:
                        if (records.Students.isEmpty()) {
                            System.out.println("Please create initial student record.");
                            System.out.println();
                            continue;
                        }
                        AddNewStudent();
                        break;
                    case 3:
                        display();
                        if (records.Students.isEmpty()) {
                            System.out.println("Pls create initial student record.");
                            System.out.println();
                            continue;
                        }
                        break;
                    case 4:
                        TotalNumberOfStudents();
                        break;
                    case 5:
                        System.out.println("Thank you for using Student's Record Manager!");
                        file.delete();
                        break;
                }
            }
        } while (choice != 5);
    }
    static void CreateInitialStudentRecord() {
        if (!records.Students.isEmpty()) {
            System.out.println("Initial data already loaded.\n");
            return;
        }
        try {
            if (file.exists() && file.length() > 0) {
                loadExistingFile();
                System.out.println("Existing student records loaded from file.\n");
                return;  
            }
            init();  
            overwriteFileWithAllRecords();
            System.out.println("Initial student records created!\n");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    static void AddNewStudent() {
        int studentID;
        String student;
        int studentGradelevel;
        while (true) {
            try {
                System.out.print("Enter Student ID: ");
                studentID = sc.nextInt();
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                sc.nextLine();
            }
        }
            System.out.print("Enter Full Name: ");
            student = sc.nextLine();
        while (true) {
            try {
                System.out.print("Enter Grade Level: ");
                studentGradelevel = sc.nextInt(); records.GradeLevel.add(studentGradelevel);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                sc.nextLine();
            } finally {
                records.IDnum.add(studentID);
                records.Students.add(student);
                System.out.println("New student record added successfully!");
                System.out.println();
            }
        }
        try {
            PrintWriter write = new PrintWriter(new FileWriter(filename, true));
            write.println(studentID+" , "+student+" , Grade "+studentGradelevel);
            write.close();
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
    static void display() {
        int recordsize = records.Students.size();
        System.out.println();
        System.out.println("--- Student Records ---");
        for (int i = 0; i < recordsize; i++) {
            int idnum = records.IDnum.get(i); String s = records.Students.get(i); int g = records.GradeLevel.get(i);
            System.out.println(idnum+", "+s+", Grade "+g);
        }
        System.out.println();
    }
    static void TotalNumberOfStudents() {
        System.out.println("Total number of students: "+records.Students.size());
        System.out.println();
    }
    static void init() {
        //Student 1
        records.IDnum.add(1001); records.Students.add("Juan Dela Cruz");  records.GradeLevel.add(8);
        //Student 2
        records.IDnum.add(1002); records.Students.add("Maria Stantos"); records.GradeLevel.add(10);
        //Student 3
        records.IDnum.add(1003); records.Students.add("Ana Robles"); records.GradeLevel.add(10);
    }
    static void overwriteFileWithAllRecords() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(filename, false));
            for (int i = 0; i < records.Students.size(); i++) {
                writer.println(records.IDnum.get(i) + " , " +
                            records.Students.get(i) + " , Grade " +
                            records.GradeLevel.get(i));
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
    public static void loadExistingFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" , ");
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                int grade = Integer.parseInt(parts[2].replace("Grade", "").trim());
                records.IDnum.add(id);
                records.Students.add(name);
                records.GradeLevel.add(grade);
            } br.close();
        } catch (Exception e) {
            System.out.println("Error loading file: "+e.getMessage());
        }
    }
}