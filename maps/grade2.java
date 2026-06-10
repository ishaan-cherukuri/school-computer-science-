import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.HashMap;

public class grade2 {
    private static Scanner sc = new Scanner(System.in);

    private static Integer readIn(String prompt) {
        System.out.print(prompt);
        String token = sc.nextLine().trim();
        
        return Integer.parseInt(token);

    }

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
        @param studentToGradeMap the map to print
    */
    public static void printGrades(Map<Student, String> studentToGradeMap) {
        System.out.println("Student Grade List");
        for (Map.Entry<Student, String> entry : studentToGradeMap.entrySet()) {
            Student s = entry.getKey();
            System.out.println(s.getLastName() + ", " + s.getFirstName()
                    + " (id " + s.getId() + "): " + entry.getValue());
                    
        }
    }

    /**
        Modifies an entry based on user input. Prints an error if an invalid student is modified.
        @param studentToGradeMap the map to modify
        @param idToStudentMap the map to associate student id with a student
    */
    public static void modifyStudent(Map<Student, String> studentToGradeMap,
                                     Map<Integer, Student> idToStudentMap) {
        Integer id = readIn("Enter student ID to modify: ");
        if (id == null) {
            return;
        }

        if (!idToStudentMap.containsKey(id)) {
            System.out.println("error: student not found");
            return;
        }

        Student student = idToStudentMap.get(id);
        System.out.print("Enter new grade for " + student + ": ");
        String newGrade = sc.nextLine().trim();
        studentToGradeMap.put(student, newGrade);
    }

    /**
        Removes a student from the map based on user input.
        @param studentToGradeMap the map to remove the student from
        @param idToStudentMap the map to associate student id with a student
    */
    public static void removeStudent(Map<Student, String> studentToGradeMap,
                                     Map<Integer, Student> idToStudentMap) {
        Integer id = readIn("Enter student ID to remove: ");
        if (id == null) {
            return;
        }

        if (!idToStudentMap.containsKey(id)) {
            System.out.println("error: student not found");
            return;
        }

        Student student = idToStudentMap.get(id);
        studentToGradeMap.remove(student);
        idToStudentMap.remove(id);
    }

    /**
        Adds a student based on user input. Prints an error if a student
        is added that already exists in the map.
        @param studentToGradeMap the map to add the student to
        @param idToStudentMap the map to associate student id with a student
    */
    public static void addStudent(Map<Student, String> studentToGradeMap,
                                  Map<Integer, Student> idToStudentMap) {
        Integer id = readIn("Enter student ID: ");
        if (id == null) {
            return;
        }

        if (idToStudentMap.containsKey(id)) {
            System.out.println("error: student with ID " + id + " already exists.");
            return;
        }

        System.out.print("Enter first name: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = sc.nextLine().trim();
        System.out.print("Enter grade: ");
        String grade = sc.nextLine().trim();

        Student student = new Student(firstName, lastName, id);
        studentToGradeMap.put(student, grade);
        idToStudentMap.put(id, student);
        System.out.println("Added " + student + " with grade " + grade + ".");
    }

    public static void main(String[] args) {
        Map<Student, String> studentToGradeMap = new TreeMap<>();
        Map<Integer, Student> idToStudentMap = new HashMap<>();

        // Starter data for quick testing
        Student s1 = new Student("John", "Adams", 101);
        Student s2 = new Student("Kelly", "Brown", 102);
        Student s3 = new Student("Carl", "Brown", 103);
        Student s4 = new Student("Joe", "Davis", 104);
        Student s5 = new Student("Sarah", "Evans", 105);

        studentToGradeMap.put(s1, "B");
        studentToGradeMap.put(s2, "A");
        studentToGradeMap.put(s3, "B+");
        studentToGradeMap.put(s4, "C");
        studentToGradeMap.put(s5, "A");

        idToStudentMap.put(s1.getId(), s1);
        idToStudentMap.put(s2.getId(), s2);
        idToStudentMap.put(s3.getId(), s3);
        idToStudentMap.put(s4.getId(), s4);
        idToStudentMap.put(s5.getId(), s5);

        System.out.println("Student Grade Map Program (Part 2)");

        boolean running = true;
        while (running) {
            String choice = printMenuAndGetChoice();

            switch (choice) {
                case "A":
                    addStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "R":
                    removeStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "M":
                    modifyStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "P":
                    printGrades(studentToGradeMap);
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
