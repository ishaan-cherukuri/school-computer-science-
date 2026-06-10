import java.util.Scanner;
import static java.lang.System.*;

public class MonsterHeapRunner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(in);
        MonsterHeap heap = new MonsterHeap();

        out.print("How many monsters did you wish to enter? :: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            out.print("Enter the ht :: ");
            int ht = sc.nextInt();
            out.print("Enter the wt :: ");
            int wt = sc.nextInt();
            out.print("Enter the age :: ");
            int age = sc.nextInt();
            heap.add(new Monster(ht, wt, age));
            out.println();
        }

        heap.print();

        while (heap.size() > 0) {
            out.println();
            out.println("getMin() - " + heap.getMin());
            out.println("removeMin() - " + heap.removeMin());
            out.println();
            heap.print();
        }
    }
}
