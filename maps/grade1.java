import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class grade1 {
    private static Scanner sc = new Scanner(System.in);

    /**
        Prints the options menu and returns the letter that the user types.
        @return the next token on the input stream
    */
    public static String printMenuAndGetChoice() {
        System.out.println();
        System.out.println("Choose an option:");
        System.out.println("A - Add student");
        System.out.println("R - Remove student");
        System.out.println("M - Modify grade");
        System.out.println("P - Print all grades");
        System.out.println("Q - Quit");
        System.out.print("Enter choice: ");
        return sc.nextLine().toUpperCase();
    }

    /**
        Prints the students and grades.
        @param gradeMap the map to print
    */
    public static void printGrades(Map<String, String> gradeMap) {
        System.out.println("Student Grade List");
        for (String key: gradeMap.keySet()) {
            System.out.println(key + ": " + gradeMap.get(key));
        }
    }

    /**
        Modifies an entry based on user input. Prints an error if an invalid student is modified.
        @param gradeMap the map to modify
    */
    public static void modifyStudent(Map<String, String> gradeMap) {
        System.out.print("Enter student name to modify: ");
        String name = sc.nextLine();

        if (!gradeMap.containsKey(name)) {
            System.out.println("error: student not found");
            return;
        }

        System.out.print("Enter new grade for " + name + ": ");
        String newGrade = sc.nextLine().trim();
        gradeMap.put(name, newGrade);
    }

    /**
        Removes a student from the map based on user input.
        @param gradeMap the map to remove the student from
    */
    public static void removeStudent(Map<String, String> gradeMap) {
        System.out.print("Enter student name to remove: ");
        String name = sc.nextLine().trim();

        if (!gradeMap.containsKey(name)) {
            System.out.println("error: student not found.");
            return;
        }

        gradeMap.remove(name);
    }

    /**
        Adds a student based on user input. Prints an error if a student
        is added that already exists in the map.
        @param gradeMap the map to add the student to
    */
    public static void addStudent(Map<String, String> gradeMap) {
        System.out.print("Enter student name to add: ");
        String name = sc.nextLine().trim();

        if (gradeMap.containsKey(name)) {
            System.out.println("error: " + name + " already exists.");
            return;
        }

        System.out.print("Enter grade for " + name + ": ");
        String grade = sc.nextLine().trim();
        gradeMap.put(name, grade);
        System.out.println("Added " + name + " with grade " + grade + ".");
    }

    public static void main(String[] args) {
        Map<String, String> gradeMap = new TreeMap<>();

        gradeMap.put("John", "B");
        gradeMap.put("Kelly", "A");
        gradeMap.put("Carl", "B+");
        gradeMap.put("Joe", "C");
        gradeMap.put("Sarah", "A");

        System.out.println("Student Grade Map Program");

        boolean running = true;
        while (running) {
            String choice = printMenuAndGetChoice();
            
            switch (choice) {
                case "A":
                    addStudent(gradeMap);
                    break;
                case "R":
                    removeStudent(gradeMap);
                    break;
                case "M":
                    modifyStudent(gradeMap);
                    break;
                case "P":
                    printGrades(gradeMap);
                    break;
                case "Q":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select A, R, M, P, or Q.");
            }
        }

        System.out.println("peace.");
    }
}