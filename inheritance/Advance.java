
public class Advance extends Ticket {
    private int daysInAdvance;

    public Advance(int daysInAdvance) {
        this.daysInAdvance = daysInAdvance;
    }

    public double getPrice() {
        if (daysInAdvance >= 10) {
            return 30.0;
        } else {
            return 40.0;
        }
    }

    public String toString() {
        return super.toString() + "\nDays in advance: " + daysInAdvance;
    }
}
