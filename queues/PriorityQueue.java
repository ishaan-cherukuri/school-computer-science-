public interface PriorityQueue {
    boolean isEmpty();
    void add(Object X);

    Object poll();
    Object peek();

    int size();
}