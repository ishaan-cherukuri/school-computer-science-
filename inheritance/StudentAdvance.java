
public class StudentAdvance extends Advance {

    public StudentAdvance(int daysInAdvance) {
        super(daysInAdvance);
    }

    public double getPrice() {
        return super.getPrice() / 2.0;
    }

    public String toString() {
        return super.toString() + "\n(Student ID required)";
    }
}
