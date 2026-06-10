import java.util.Random;

public class Sorts {

    private int[] nos;
    private int steps;

    // Constructs a default nosay of size 10
    public Sorts() {
        nos = new int[10];
        nos[0] = -10001;
        nos[1] = 3;
        nos[2] = 7;
        nos[3] = 19;
        nos[4] = 15;
        nos[5] = 19;
        nos[6] = 7;
        nos[7] = 3;
        nos[8] = 19;
        nos[9] = -100;
    }

    public Sorts(int[] temp) {
        nos = temp;
    }

    // Constructs an nosay with size random Sorts from [0,range)
    public Sorts(int size, int range) {
        nos = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            nos[i] = rand.nextInt(range);
        }
    }

    // Constructs an nosay of random Sorts [0-range) nosay of size count with a seed
    public Sorts(int count, int range, long seed) {
        nos = new int[count];
        Random rand = new Random(seed);
        for (int i = 0; i < count; i++) {
            nos[i] = rand.nextInt(range);
        }
    }

    // Ordered nosay constructor
    public Sorts(int count, boolean ordered) {
        nos = new int[count];
        if (ordered) {
            for (int i = 0; i < count; i++)
                nos[i] = i;
        } else {
            for (int i = 0; i < count; i++)
                nos[i] = count - i;
        }
    }

    public int getSteps() {
        return steps;
    }

    public void display() {
        for (int x : nos)
            System.out.print(x + " ");
        System.out.println();
    }

    public int[] getNos() {
        return nos;
    }

    public void swap(int x, int y) {
        int temp = nos[x];
        nos[x] = nos[y];
        nos[y] = temp;
        steps += 3; // for the 3 assignments
    }

    // Bubble Sort
    public void bubbleSort() {
        steps = 0;
        boolean swapped = true;
        steps++;
        int lastSwap = nos.length - 1;
        steps++;
        int temp = 0;
        steps++;

        for (int i = 0; i < nos.length; i++) {
            steps += 3; // loop control and check
            if (swapped) {
                swapped = false;
                steps++;
                for (int j = 0; j < lastSwap; j++) {
                    steps += 3;
                    if (nos[j] > nos[j + 1]) {
                        swap(j, j + 1);
                        swapped = true;
                        steps++;
                        temp = j;
                        steps++;
                    }
                }
                lastSwap = temp;
                steps++;
            }
        }
    }


    // Insertion Sort with step counting
    public void insertionSort() {
        steps = 0;
        int n = nos.length;
        steps++;

        for (int i = 1; i < n; i++) {
            steps += 3; 
            int key = nos[i];
            steps++;
            int j = i - 1;
            steps++;

            while (j >= 0 && nos[j] > key) {
                steps += 2; 
                nos[j + 1] = nos[j];
                steps++;
                j--;
                steps++;
            }

            nos[j + 1] = key;
            steps++;
        }
    }

    public void selectionSort() {
        steps = 0;
        int n = nos.length;
        steps++;

        for (int i = 0; i < n - 1; i++) {
            steps += 3;
            int minIndex = i;
            steps++;

            for (int j = i + 1; j < n; j++) {
                steps += 3; 
                if (nos[j] < nos[minIndex]) {
                    minIndex = j;
                    steps++;
                }
            }

            if (minIndex != i) {
                swap(i, minIndex);
                steps++;
            }
        }
    }
    public void mergeSort(int l, int m, int r) {
        steps += 3; 
    
        int n1 = m - l + 1;
        int n2 = r - m;
        steps += 2; 
    
        int L[] = new int[n1];
        int R[] = new int[n2];
        steps += 2; 
    
        for (int i = 0; i < n1; ++i) {
            steps += 2; 
            L[i] = nos[l + i];
            steps++; 
        }
    
        for (int j = 0; j < n2; ++j) {
            steps += 2;
            R[j] = nos[m + 1 + j];
            steps++; 
        }
    
        int i = 0, j = 0;
        int k = l;
        steps += 3; 
    
        while (i < n1 && j < n2) {
            steps += 2; 
            if (L[i] <= R[j]) {
                steps++; 
                nos[k] = L[i];
                steps++; 
                i++;
                steps++; 
            } else {
                nos[k] = R[j];
                steps++; 
                j++;
                steps++;
            }
            k++;
            steps++; 
        }
    
        while (i < n1) {
            steps++; 
            nos[k] = L[i];
            steps++; 
            i++;
            k++;
            steps += 2;
        }
    
        while (j < n2) {
            steps++; 
            nos[k] = R[j];
            steps++; 
            j++;
            k++;
            steps += 2; 
        }
    }
    
    public void mergeSort(int l, int r) {
        steps += 2; 
        if (l < r) {
            steps++; 
    
            int m = (l + r) / 2;
            steps++;
    
            mergeSort(l, m);
            steps++; 
            mergeSort(m + 1, r);
            steps++; 
    
            mergeSort(l, m, r);
            steps++; 
        }
    }
    public void insertionSort2() {
        steps = 0;
        int n = nos.length;
        steps++;
    
        for (int i = 1; i < n; i++) {
            steps += 3;
            int key = nos[i];
            steps++;
            int j = i - 1;
            steps++;
    
            while (j >= 0 && (nos[j] > key || nos[j] == key)) {
                steps += 2;
                nos[j + 1] = nos[j];
                steps++;
                j--;
                steps++;
            }
    
            nos[j + 1] = key;
            steps++;
            nos[j + 1] = key;
            steps++;
        }
    }
    
    

    public static void main(String[] args) {

        Sorts one;
        int[] counts = {1000, 2500, 5000, 7500, 10000};
        for (int count: counts) {
            one = new Sorts(count, false);
            StopWatch timer = new StopWatch();

            timer.start();
            one.insertionSort2();
            timer.stop();
            System.out.println("Bubble Sort Steps: " + one.getSteps());

        }
         

        // Sorts two = new Sorts();
        // timer.reset();
        // timer.start();
        // two.insertionSort();
        // timer.stop();
        // // two.display();
        // System.out.println("Insertion Sort Steps: " + two.getSteps());
        // System.out.println("Insertion Sort Time: " + timer.getElapsedTime() + " milliseconds.");
        // System.out.println();

        // Sorts three = new Sorts();
        // timer.reset();
        // timer.start();
        // three.selectionSort();
        // timer.stop();
        // // three.display();
        // System.out.println("Selection Sort Steps: " + three.getSteps());
        // System.out.println("Selection Sort Time: " + timer.getElapsedTime() + " milliseconds.");
    }
}
