import java.util.Stack;
import java.util.Scanner;

public class Stacks_Three_problem_set {
    public static void breakIntoDigis() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int n = scanner.nextInt();

        Stack<Integer> res = new Stack<>();

        if (n == 0) {
            System.out.println(0);
            return;
        }
        while (n > 0) {
            int i = n % 10;
            res.push(i);
            n = n / 10;
        }
        while (!res.isEmpty()) {
            System.out.print(res.pop());
            if (!res.isEmpty()) {
                System.out.print(" ");
            }
        }
        System.out.println();
        
    }

    public static void reverseSetences() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Sentnces: ");
        String s = scanner.nextLine();
        String[] tokens = s.split(" ");
        Stack<String> res = new Stack<String>();
        int first = 0;
        String firstWord;
        String curr;
        for (String x: tokens) {
            res.push(x.toLowerCase());
            if (x.endsWith(".")) {
                first = 0;
                while (!res.isEmpty()) {
                    if (first == 0) {
                        firstWord = res.pop();
                        firstWord = firstWord.substring(0, firstWord.length() - 1);
                        firstWord = firstWord.substring(0, 1).toUpperCase() + firstWord.substring(1);
                        first = 1;
                        System.out.print(firstWord + " ");
                        continue;
                    }
                    curr = res.pop();
                    if (res.isEmpty()) {
                        System.out.print(curr + ". ");
                    } 
                    else {
                        System.out.print(curr + " ");
                    }
                }
                
            }
        }
        System.out.println();
        
    }
    public static void driveWay() {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> driveway = new Stack<>();
        Stack<Integer> street = new Stack<>();
      
        while (true) {
            System.out.print("Enter license plate (or 0 to stop): ");
            int licensePlate = scanner.nextInt();
            
            if (licensePlate == 0) {
                break;
            }
            
            if (licensePlate > 0) {
                driveway.push(licensePlate);
                System.out.println("Car " + licensePlate + " added to driveway");
            } else {
                int carToRemove = Math.abs(licensePlate);
                
                if (driveway.contains(carToRemove)) {
                    while (!driveway.isEmpty()) {
                        int car = driveway.pop();
                        if (car == carToRemove) {
                            break;
                        } else {
                            street.push(car);
                        }
                    }
                    
                    while (!street.isEmpty()) {
                        int car = street.pop(); 
                        driveway.push(car);
                    }
                }

                 else {
                    System.out.println("Car " + carToRemove + " not found in lot.");
                }
            }
            
            System.out.print("Driveway: ");
            if (driveway.isEmpty()) {
                System.out.println("empty");
            } else {
                System.out.println(driveway);
            }

        }
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        // breakIntoDigis();
        // reverseSetences();
        driveWay();
    }
}
