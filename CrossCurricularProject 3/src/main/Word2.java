package main;

public class Word2 {
    String root;
    int tense;

    public Word2(String input) {
        this.root = input.toLowerCase();
        this.tense = 0;
        detectConjugation();
    }

    public boolean isVerb() {
        return tense > 0;
    }

    private void detectConjugation() {
        if (root.endsWith("ied")) {
            tense = 1;
            root = root.substring(0, root.length() - 3) + "y";
        } else if (root.endsWith("ed")) {
            tense = 1;
            root = root.substring(0, root.length() - 2);
        } else if (root.endsWith("ing")) {
            tense = 2;
            root = root.substring(0, root.length() - 3);
        } else if (root.endsWith("ies")) {
            tense = 3;
            root = root.substring(0, root.length() - 3) + "y";
        } else if (root.endsWith("es")) {
            tense = 3;
            root = root.substring(0, root.length() - 2);
        }
    }
}