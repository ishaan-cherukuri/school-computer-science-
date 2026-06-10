import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class WaitLine {
    private Queue<Patient> patients;

    public WaitLine() {
        patients = new LinkedList<Patient>();
    }

    public void addPatient(String name) {
        patients.add(new Patient(name));
    }

    public Patient removePatient() {
        if (patients.isEmpty()) {
            return null;
        }
        Patient nextPatient = patients.remove();
        nextPatient.setExitTime(System.currentTimeMillis());
        return nextPatient;
    }

    public double averageWaitTimeSeconds() {
        Queue<Patient> two = new LinkedList<Patient>(patients);
        System.out.println(two);
        long total = 0;
        while (!two.isEmpty()) {
            total += two.remove().getWaitTime();
        }
        return (total / (double) patients.size());
    }

    public void displayQueue() {

        System.out.println("current queue (front -> back):");
        System.out.println(patients);

        }
        
    
    

    public static void main(String[] args) {
        WaitLine waitLine = new WaitLine();
        Scanner sc = new Scanner(System.in);
        int choice;
        boolean isGood = true;
        while (isGood) {
            System.out.println("Menu");
            System.out.println("1. Add Patient");
            System.out.println("2. Remove Patient");
            System.out.println("3. Average Wait Time");
            System.out.println("4. Display Queue");
            System.out.println("5. End");
            System.out.println("type 1,2,3,4 or 5");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter patient name: ");
                    String name = sc.next();
                    waitLine.addPatient(name);
                    System.out.println("Added: " + name.trim());
                    break;
                case 2:
                    Patient removed = waitLine.removePatient();
                    if (removed == null) {
                        System.out.println("no patients to remove.");
                    } 
                    else {
                        System.out.println("now seeing: " + removed.getName());
                        System.out.println("who waited: " + removed.getTotalTime() / 1000.0 + " seconds");
                    }
                    break;
                case 3:
                    double avg = waitLine.averageWaitTimeSeconds();
                    System.out.println("Average wait time : " + avg + " seconds");
                    break;
                case 4:
                    waitLine.displayQueue();
                    break;
                case 5:
                    isGood = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

}

