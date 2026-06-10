import java.util.ArrayList;

public class LiverTransplantQueue implements PriorityQueue {
    ArrayList<Patient> pq;
    
    public LiverTransplantQueue() {
        pq = new ArrayList<Patient>();
    }

    public boolean isEmpty() {
        return pq.isEmpty();
    }
    public void add(Object x) {
        Patient y = (Patient) x;
        double priority = y.getCompositeScore();
        int index = 0;
        while ((index < pq.size()) && (!(priority > pq.get(index).getCompositeScore()))) {
            index++;
        }
        pq.add(index, y);
    }

    public Object poll() {
        if (pq.isEmpty()) {
            return null;
        }
        return pq.remove(0);
    }

    public Object peek() {
        if (pq.isEmpty()) {
            return null;
        }
        return pq.get(0);
    }

    public int size() {
        return pq.size();
    }

    public String toString() {
        return pq.toString();
    }



}
