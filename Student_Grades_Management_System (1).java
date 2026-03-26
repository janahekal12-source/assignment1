import java.util.Scanner;

public class Student_Grades_Management_System {

    static Scanner input = new Scanner(System.in);

    // Methods for input
    static int inputStudentID() {
        System.out.print("Enter Student ID: ");
        return input.nextInt();
    }

    static String inputStudentName() {
        input.nextLine(); // clear buffer
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty! Enter again: ");
            name = input.nextLine();
        }
        return name;
    }

    static int inputNumberOfSubjects() {
        System.out.print("Enter number of subjects: ");
        int n = input.nextInt();
        while (n <= 0) {
            System.out.print("Invalid number! Enter again: ");
            n = input.nextInt();
        }
        return n;
    }

    static int[] inputMarks(int n) {
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            marks[i] = input.nextInt();
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("Invalid mark! Enter again: ");
                marks[i] = input.nextInt();
            }
        }
        return marks;
    }

    // Methods for calculations
    static double calculateAverage(int[] marks) {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }

    static int getMaxMark(int[] marks) {
        int max = marks[0];
        for (int m : marks) if (m > max) max = m;
        return max;
    }

    static int getMinMark(int[] marks) {
        int min = marks[0];
        for (int m : marks) if (m < min) min = m;
        return min;
    }

    static char calculateGrade(double avg) {
        if (avg >= 90) return 'A';
        else if (avg >= 80) return 'B';
        else if (avg >= 70) return 'C';
        else if (avg >= 60) return 'D';
        else return 'F';
    }

    static String passFail(double avg) {
        return (avg >= 60) ? "Passed" : "Failed";
    }

    static void printResult(int id, String name, double avg, int max, int min, char grade, String status) {
        System.out.println("\n===== Student Result =====");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Average: " + avg);
        System.out.println("Max Mark: " + max);
        System.out.println("Min Mark: " + min);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + status);
        System.out.println("===========================");
    }

    // Search by ID
    static int searchByID(int[] ids, int targetID) {
        for (int i = 0; i < ids.length; i++) {
            if (ids[i] == targetID) return i;
        }
        return -1;
    }

    // Search by Name
    static int searchByName(String[] names, String targetName) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(targetName)) return i;
        }
        return -1;
    }

    public static void main(String[] args) {

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();
        while (numberOfStudents <= 0) {
            System.out.print("Invalid number! Enter again: ");
            numberOfStudents = input.nextInt();
        }

        // Arrays to store all students
        int[] ids = new int[numberOfStudents];
        String[] names = new String[numberOfStudents];
        int[][] subjects = new int[numberOfStudents][];
        int[] subjectsCount = new int[numberOfStudents];
        double[] averages = new double[numberOfStudents];
        int[] maxMarks = new int[numberOfStudents];
        int[] minMarks = new int[numberOfStudents];
        char[] grades = new char[numberOfStudents];
        String[] status = new String[numberOfStudents];

        // Input data
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            ids[i] = inputStudentID();
            names[i] = inputStudentName();
            subjectsCount[i] = inputNumberOfSubjects();
            subjects[i] = inputMarks(subjectsCount[i]);

            averages[i] = calculateAverage(subjects[i]);
            maxMarks[i] = getMaxMark(subjects[i]);
            minMarks[i] = getMinMark(subjects[i]);
            grades[i] = calculateGrade(averages[i]);
            status[i] = passFail(averages[i]);
        }

        System.out.println("\nAll students processed.");

        // Search functionality
        int searchChoice;
        do {
            System.out.println("\nSearch Student:");
            System.out.println("1. By ID");
            System.out.println("2. By Name");
            System.out.println("3. Exit Search");
            System.out.print("Enter choice: ");
            searchChoice = input.nextInt();

            if (searchChoice == 1) {
                System.out.print("Enter Student ID to search: ");
                int targetID = input.nextInt();
                int index = searchByID(ids, targetID);
                if (index != -1) {
                    printResult(ids[index], names[index], averages[index], maxMarks[index], minMarks[index], grades[index], status[index]);
                } else {
                    System.out.println("Student not found!");
                }
            } else if (searchChoice == 2) {
                input.nextLine();
                System.out.print("Enter Student Name to search: ");
                String targetName = input.nextLine();
                int index = searchByName(names, targetName);
                if (index != -1) {
                    printResult(ids[index], names[index], averages[index], maxMarks[index], minMarks[index], grades[index], status[index]);
                } else {
                    System.out.println("Student not found!");
                }
            }

        } while (searchChoice != 3);

        System.out.println("\nSearch ended.");
    }
}