import java.io.*;
import java.util.*;

public class TomSawyer {

    private Map<String, Integer> wordMap;

    public TomSawyer(String filename) {
        wordMap = new TreeMap<>(); 

        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNext()) {
                String raw = scanner.next();
                String word = raw.toLowerCase();
                word = word.replaceAll("^[^a-z']+", "");   
                word = word.replaceAll("[^a-z']+$", "");   

                if (!word.isEmpty()) {
                    wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' not found.");
        }
    }

    public void printMap() {
        System.out.println("=== Full Word Frequency Map ===");
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.printf("%-25s %d%n", entry.getKey(), entry.getValue());
        }
        System.out.println("Total unique words: " + wordMap.size());
    }

    public Set<String> getWordsAppearingOnce() {
        Set<String> onceSet = new TreeSet<>();
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() == 1) {
                onceSet.add(entry.getKey());
            }
        }
        return onceSet;
    }

    public Set<String> getAndPrintWordsMoreThanTen() {
        Set<String> moreThanTen = new TreeSet<>();

        System.out.println("=== Words Appearing More Than 10 Times ===");
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() > 10) {
                moreThanTen.add(entry.getKey());
                System.out.printf("%-25s %d%n", entry.getKey(), entry.getValue());
            }
        }
        System.out.println("Total words appearing > 10 times: " + moreThanTen.size());
        return moreThanTen;
    }

    public static void main(String[] args) {
        TomSawyer ts = new TomSawyer("tomSawyer.txt");

        ts.printMap();
        System.out.println();

        Set<String> onceWords = ts.getWordsAppearingOnce();
        System.out.println("=== Words Appearing Exactly Once ===");
        for (String w : onceWords) {
            System.out.println(w);
        }
        System.out.println("Total words appearing once: " + onceWords.size());
        System.out.println();

        ts.getAndPrintWordsMoreThanTen();
    }
}
