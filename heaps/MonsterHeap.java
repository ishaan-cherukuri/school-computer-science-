import java.util.ArrayList;
import static java.lang.System.*;

public class MonsterHeap {
    private ArrayList<Monster> heap;
    private int size;

    public MonsterHeap() {
        heap = new ArrayList<Monster>();
        heap.add(null);
        size = 0;
    }

    public void add(Monster m) {
        heap.add(m);
        size++;
        swapUp(size);
    }

    private void swapUp(int i) {
        while (i > 1 && heap.get(i).compareTo(heap.get(i / 2)) < 0) {
            Monster temp = heap.get(i);
            heap.set(i, heap.get(i / 2));
            heap.set(i / 2, temp);
            i = i / 2;
        }
    }

    public Monster getMin() {
        return heap.get(1);
    }

    public Monster removeMin() {
        Monster min = heap.get(1);
        heap.set(1, heap.get(size));
        heap.remove(size);
        size--;
        if (size > 0) swapDown(1);
        return min;
    }

    private void swapDown(int i) {
        while (i * 2 <= size) {
            int left = i * 2;
            int right = i * 2 + 1;
            int min = left;
            if (right <= size && heap.get(right).compareTo(heap.get(left)) < 0)
                min = right;
            if (heap.get(i).compareTo(heap.get(min)) > 0) {
                Monster temp = heap.get(i);
                heap.set(i, heap.get(min));
                heap.set(min, temp);
                i = min;
            } else {
                break;
            }
        }
    }

    public int size() {
        return size;
    }

    public void print() {
        out.print("[");
        for (int i = 1; i <= size; i++) {
            out.print(heap.get(i));
            if (i < size) out.print(", ");
        }
        out.println("]");
    }
}
