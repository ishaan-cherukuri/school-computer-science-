package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Sentence {
    ArrayList<String> words;
    private Map<String, String> dictionary;

    public Sentence(String sentence) {
        if (".,!?".contains(sentence.substring(sentence.length() - 1))) {
            sentence = sentence.substring(0, sentence.length() - 1) + " " + sentence.substring(sentence.length() - 1);
        }

        this.words = new ArrayList<String>();
        this.dictionary = new HashMap<String, String>();
        sentence += " ";
        while (sentence.contains(" ")) {
            this.words.add(sentence.substring(0, sentence.indexOf(" ")).trim());
            sentence = sentence.substring(sentence.indexOf(" ") + 1);
        }

        loadDictionary();
    }

    public void loadDictionary() {
        File file = new File("match.txt");

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                dictionary.put(
                    line.substring(0, line.indexOf(" ")),
                    line.substring(line.indexOf(" ")).trim()
                );
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void translate() {
        for (String token : words) System.out.print(token + " ");
        System.out.print(" ===> ");
        for (String token : words) System.out.print(translate(token));
        System.out.println();
    }

    public String translate(String word) {
        Word w = new Word(word);
        String chineseSuffix = w.tense == 1 ? "了" : w.tense == 2 ? "着" : "";

        if (w.tense == 0) {
            return dictionary.getOrDefault(w.root, word);
        }

        if (dictionary.containsKey(w.root)) return dictionary.get(w.root) + chineseSuffix;
        if (dictionary.containsKey(w.root + "e")) return dictionary.get(w.root + "e") + chineseSuffix;
        if (w.root.length() > 1 && w.root.charAt(w.root.length() - 1) == w.root.charAt(w.root.length() - 2)) {
            String deduplicated = w.root.substring(0, w.root.length() - 1);
            if (dictionary.containsKey(deduplicated)) return dictionary.get(deduplicated) + chineseSuffix;
        }

        return dictionary.getOrDefault(w.root, word);
    }

    public static void main(String[] args) {
        Sentence phrase = new Sentence("I am beautiful");
        phrase.translate();

        phrase = new Sentence("I like dog");
        phrase.translate();

        phrase = new Sentence("I danced good");
        phrase.translate();

        phrase = new Sentence("What is that?");
        phrase.translate();
    }
}
