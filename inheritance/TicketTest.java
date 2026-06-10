
public class TicketTest {
    public static void main(String[] args) {
        // Create Advance tickets
        Advance advanceEarly = new Advance(15); // 10+ days → $30
        Advance advanceLate = new Advance(5);   // <10 days → $40

        // Create StudentAdvance tickets
        StudentAdvance studentEarly = new StudentAdvance(15); // half of $30 → $15
        StudentAdvance studentLate = new StudentAdvance(5);   // half of $40 → $20

        // Print details
        System.out.println("=== Advance Tickets ===");
        System.out.println(advanceEarly);
        System.out.println();
        System.out.println(advanceLate);

        System.out.println("\n=== Student Advance Tickets ===");
        System.out.println(studentEarly);
        System.out.println();
        System.out.println(studentLate);
    }
}
