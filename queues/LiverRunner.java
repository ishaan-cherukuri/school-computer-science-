public class LiverRunner {
    public static void main(String[] args) {
        LiverTransplantQueue pq = new LiverTransplantQueue();
        pq.add(new Patient("Smith", 35, 120, 95));      // High MELD, moderate wait, good match
        pq.add(new Patient("Chen", 20, 200, 80));       // Lower MELD, long wait, decent match
        pq.add(new Patient("Jones", 38, 45, 100));      // Very high MELD, short wait, perfect match
        pq.add(new Patient("Wong", 30, 300, 75));       // Moderate MELD, very long wait, ok match
        pq.add(new Patient("Gupta", 25, 150, 90));      // Low-moderate MELD, moderate wait, good match
        pq.add(new Patient("Garcia", 15, 50, 60));      // Low MELD, short wait, poor match
        pq.add(new Patient("Brown", 36, 180, 85));      // High MELD, long wait, good match
        System.out.println("The list is");
        System.out.println(pq);
        while (pq.size() > 0) {
            System.out.println("The next patient for the liver transplant is");
            System.out.println(pq.poll());
            System.out.println();
        }
    }
}
