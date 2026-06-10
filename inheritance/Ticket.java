
import java.util.Random;

public abstract class Ticket {
    private int serialNumber;

    public Ticket() {
        serialNumber = getNextSerialNumber();
    }

    public abstract double getPrice();

    public String toString() {
        return "Number: " + serialNumber + "\nPrice: " + getPrice();
    }

    private static int getNextSerialNumber() {
        Random rand = new Random();
        return rand.nextInt(1, 1001);
    }
}
