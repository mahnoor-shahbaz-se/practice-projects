import java.util.Scanner;

/**
 * Student Grade Calculator
 * Takes student marks, calculates average, assigns grade and shows a result report.
 * Author: Mahnoor Shahbaz
 */
public class StudentGradeCalculator {

    // ─── CONSTANTS ───────────────────────────────────────────
    static final int MAX_MARKS = 100;
    static final int PASS_MARKS = 50;

    // ─── PAD RIGHT FOR FORMATTING ─────────────────────────────
    public static String padRight(String text, int width) {
        while (text.length() < width) text += " ";
        return text;
    }

    // ─── GET MARKS FOR EACH SUBJECT ───────────────────────────
    public static int getSubjectMarks(Scanner scanner, int subjectNumber) {
        int marks = -1;
        while (marks < 0 || marks > MAX_MARKS) {
            System.out.print("Enter marks for Subject " + subjectNumber + " (0-100): ");
            marks = Integer.parseInt(scanner.nextLine());
            if (marks < 0 || marks > MAX_MARKS) {
                System.out.println("Invalid! Marks must be between 0 and 100. Try again.");
            }
        }
        return marks;
    }

    // ─── GET GRADE FROM AVERAGE ───────────────────────────────
    public static String getGrade(double average) {
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    // ─── GET REMARKS FROM GRADE ───────────────────────────────
    public static String getRemarks(String grade) {
        switch (grade) {
            case "A+": return "Outstanding";
            case "A":  return "Excellent";
            case "B":  return "Good";
            case "C":  return "Satisfactory";
            case "D":  return "Needs Improvement";
            default:   return "Fail";
        }
    }

    // ─── DISPLAY RESULT REPORT ────────────────────────────────
    public static void displayReport(String studentName, int subjectCount,
                                     int totalMarks, double average) {
        String grade   = getGrade(average);
        String remarks = getRemarks(grade);
        String status  = (average >= PASS_MARKS) ? "PASS" : "FAIL";
        String line    = "============================================";
        String divider = "--------------------------------------------";

        System.out.println("\n" + line);
        System.out.println("           STUDENT GRADE REPORT             ");
        System.out.println(line);
        System.out.println("  " + padRight("Student  :", 12) + studentName);
        System.out.println("  " + padRight("Subjects :", 12) + subjectCount);
        System.out.println("  " + padRight("Total    :", 12) + totalMarks + " / " + (subjectCount * MAX_MARKS));
        System.out.println("  " + padRight("Average  :", 12) + String.format("%.2f%%", average));
        System.out.println("  " + padRight("Grade    :", 12) + grade);
        System.out.println("  " + padRight("Remarks  :", 12) + remarks);
        System.out.println(divider);
        System.out.println("  " + padRight("Status   :", 12) + status);
        System.out.println(line);
    }

    // ─── MAIN METHOD ──────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== STUDENT GRADE CALCULATOR ===");

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjectCount = Integer.parseInt(scanner.nextLine());

        int totalMarks = 0;
        for (int i = 1; i <= subjectCount; i++) {
            totalMarks += getSubjectMarks(scanner, i);
        }

        double average = (double) totalMarks / subjectCount;
        displayReport(studentName, subjectCount, totalMarks, average);

        scanner.close();
    }
}