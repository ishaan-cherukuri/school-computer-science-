import java.util.ArrayList;
import static java.lang.System.*;

public class Heap {
    private ArrayList<Integer> heap;
    private int size;

    public Heap() {
        heap = new ArrayList<Integer>();
        heap.add(0);
        size = 0;
    }

    public void add(int val) {
        heap.add(val);
        size++;
        swapUp(size);
    }

    private void swapUp(int i) {
        while (i > 1 && heap.get(i) > heap.get(i / 2)) {
            int temp = heap.get(i);
            heap.set(i, heap.get(i / 2));
            heap.set(i / 2, temp);
            i = i / 2;
        }
    }

    public int remove() {
        int root = heap.get(1);
        heap.set(1, heap.get(size));
        heap.remove(size);
        size--;
        if (size > 0) swapDown(1);
        return root;
    }

    private void swapDown(int i) {
        while (i * 2 <= size) {
            int left = i * 2;
            int right = i * 2 + 1;
            int max = left;
            if (right <= size && heap.get(right) > heap.get(left))
                max = right;
            if (heap.get(i) < heap.get(max)) {
                int temp = heap.get(i);
                heap.set(i, heap.get(max));
                heap.set(max, temp);
                i = max;
            } else {
                break;
            }
        }
    }

    public void print() {
        out.println("PRINTING THE HEAP!");
        int level = 1;
        int count = 0;
        int currentLevel = 0;
        for (int i = 1; i <= size; i++) {
            if (count == 0) {
                int spaces = Math.max(0, size - 2 - currentLevel * 2);
                for (int s = 0; s < spaces; s++) out.print(" ");
            }
            out.print(heap.get(i));
            count++;
            if (count == level) {
                out.println();
                level *= 2;
                count = 0;
                currentLevel++;
            } else {
                out.print("  ");
            }
        }
        if (count > 0) out.println();
        out.println();
    }
}
