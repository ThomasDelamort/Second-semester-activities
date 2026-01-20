import java.util.Scanner;
import java.util.ArrayList;
 
public class ACT3TryCatchFinally {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> students = new ArrayList<>();
    static ArrayList<Integer> scores = new ArrayList<>();
    static ArrayList<String> studentswithhighest = new ArrayList<>();
    public static void main (String[] args) {
        String student;
        int score;
        boolean inputing = true;
       
        while (inputing) {
            System.out.print("Enter student name (or 'stop' to finish): ");
            student = sc.nextLine();
            if (student.equalsIgnoreCase("stop")) {
                student = "";
                inputing = false;
                break;
            }
            boolean valid = false;
            score = 0;
 
                while (!valid) {
                    try {
                        System.out.print("Enter score for " + student + ": ");
                        score = sc.nextInt();
                       
                        if (score < 0 || score > 100) {
                            throw new Exception("Score must be 0-100.");
                        }
                    valid = true;
 
                    } catch (NumberFormatException numforex) {
                        System.out.println("Invalid input. Please enter an integer.");
                        score = 0;
                    } catch (Exception e) {
                        System.out.println("Invalid score. " + e.getMessage());
                        score = 0;
                    } finally {
                        System.out.println("Score input attempt processed.\n");
                    }
                    sc.nextLine();
                }
            scores.add(score);
            students.add(student);
        }
        System.out.println();
        System.out.println("Students and Scores: ");
        int size = students.size();
        for (int i = 0; i < size; i++) {
            System.out.println(students.get(i) + " - " + scores.get(i));
        }
        // Get Average
        double total = 0;
        for (int s : scores) total += s;
        double avg = (scores.size() > 0) ? total / scores.size() : 0;
 
        // Get Highest Score and Scorer
        int high = scores.get(0);
        String high_scorer = students.get(0);
        int hsize = students.size();
        for (int i = 1; i < hsize; i++) {
            if (scores.get(i) > high) {
                high = scores.get(i);
                high_scorer = students.get(i);
            }
        }
        System.out.println();   
        System.out.println("Average score: " + avg);
        System.out.print("Highest score: " + high + " achieved by: " + high_scorer);
    }  
}
