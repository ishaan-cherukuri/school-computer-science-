package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Sentence2 {
	String initial;
    ArrayList<String> words;
    private Map<String, String> dictionary;

    public Sentence2(String sentence) {
    	initial=sentence;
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
        simplifySentence();
        loadDictionary();
    }
    
    public void simplifySentence() {
    	for(int i=0;i<words.size();i++) {
    		String john=words.get(i);
    		
    		if(john.contains("'")) {
    			if(john.endsWith("n't")) {
    				words.set(i,john.substring(0,john.length()-3));
    				words.add(i+1,"not");
    			} else if(john.endsWith("'s")) {
    				words.set(i,john.substring(0,john.length()-2));
    				words.add(i+1,"is");
    			} else if(john.endsWith("'re")) {
    				words.set(i,john.substring(0,john.length()-3));
    				words.add(i+1,"are");
    			} else if(john.endsWith("'ll")) {
    				words.set(i,john.substring(0,john.length()-3));
    				words.add(i+1,"will");
    			} else if(john.endsWith("'d")) {
    				words.set(i,john.substring(0,john.length()-2));
    				words.add(i+1,"would");
    			} else if(john.endsWith("'m")) {
    				words.set(i,john.substring(0,john.length()-2));
    				words.add(i+1,"am");
    			}
    		}
    	}
    	
    	//System.out.println(words);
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
    	System.out.print(initial+" ===> ");
        for (String token : words) System.out.print(token + " ");
        System.out.print(" ===> ");
        for (String token : words) System.out.print(translate(token));
        System.out.println();
    }

    public String translate(String word) {
        Word2 w = new Word2(word);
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
        Sentence2 phrase = new Sentence2("I'm beautiful");
        phrase.translate();
        
        phrase = new Sentence2("No you're not!");
        phrase.translate();
        
        phrase = new Sentence2("Don't eat the fruit!");
        phrase.translate();
        
        phrase = new Sentence2("She's the fruit!");
        phrase.translate();

        phrase = new Sentence2("I like a dog");
        phrase.translate();

        phrase = new Sentence2("I danced good!");
        phrase.translate();
        
        phrase = new Sentence2("You danced bad!");
        phrase.translate();

        phrase = new Sentence2("What's that?");
        phrase.translate();
    }
}