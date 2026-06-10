import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;

public class ConnectionsRunner {
    public static void main(String[] args) {
        ArrayList<Node> nodes = new ArrayList<Node>();
        nodes.add(new Node("Animal groups", "GAGGLE"));
        nodes.add(new Node("Animal groups", "PACK"));
        nodes.add(new Node("Animal groups", "POD"));
        nodes.add(new Node("Animal groups", "PRIDE"));
        nodes.add(new Node("Things associated with slowness", "GLACIER"));
        nodes.add(new Node("Things associated with slowness", "MOLASSES"));
        nodes.add(new Node("Things associated with slowness", "SLOTH"));
        nodes.add(new Node("Things associated with slowness", "TRAFFIC"));
        nodes.add(new Node("Words with a silent W", "CARTWRIGHT"));
        nodes.add(new Node("Words with a silent W", "TWO"));
        nodes.add(new Node("Words with a silent W", "WRATH"));
        nodes.add(new Node("Words with a silent W", "WRESTLE"));
        nodes.add(new Node("Words that sound like letter pairs", "ANY"));
        nodes.add(new Node("Words that sound like letter pairs", "EMMY"));
        nodes.add(new Node("Words that sound like letter pairs", "ENVY"));
        nodes.add(new Node("Words that sound like letter pairs", "OKAY"));

        Connections game = new Connections(nodes);

        System.out.println("        Create four groups of four!        ");
        System.out.println("+-------------+-------------+-------------+-------------+");
        System.out.println("|    OKAY     |    SLOTH    |     ANY     |     TWO     |");
        System.out.println("+-------------+-------------+-------------+-------------+");
        System.out.println("|    WRATH    |   TRAFFIC   |    PRIDE    |    ENVY     |");
        System.out.println("+-------------+-------------+-------------+-------------+");
        System.out.println("| CARTWRIGHT  |  MOLASSES   |   WRESTLE   |    PACK     |");
        System.out.println("+-------------+-------------+-------------+-------------+");
        System.out.println("|     POD     |    EMMY     |   GAGGLE    |   GLACIER   |");
        System.out.println("+-------------+-------------+-------------+-------------+");
        System.out.println("        Mistakes Remaining: ● ● ● ●       ");


        Scanner sc = new Scanner(System.in);
        System.out.println("\n\n");
        String input;
        String rep = "";
        int mistakeCounter = 4;
        int groupsFound = 0;
        ArrayList<ArrayList<String>> previousGuesses = new ArrayList<>();
        while (mistakeCounter > 0 && groupsFound < 4) {
            rep = "";
            for (int i = 0; i < mistakeCounter; i++) {
                rep += "● ";
            }
            System.out.println("Would you like to shuffle? (y/n)");
            String shuffleInput = sc.nextLine().trim().toLowerCase();
            if (shuffleInput.equals("y")) {
                ArrayList<String> shuffled = game.shuffle();
                System.out.println("\nShuffled board:");
                System.out.println("+-------------+-------------+-------------+-------------+");
                for (int i = 0; i < shuffled.size(); i++) {
                    System.out.printf("| %-12s", shuffled.get(i));
                    if ((i + 1) % 4 == 0) {
                        System.out.println("|");
                        System.out.println("+-------------+-------------+-------------+-------------+");
                    }
                }
                System.out.println();
            }
            do {
                System.out.println("Enter your guesses (4 words seperated by at least one space): \nMistakes Remaining: " + rep);
                input = sc.nextLine();
                if (game.isAbleToParse(input)) {
                    break;
                }
                else {
                    System.out.println("Your input was entered in an incorrect format.\nMistakes Remaining: " + rep);
                }
            } while (!(game.isAbleToParse(input)));
            ArrayList<String> guess = game.parse(input);
            ArrayList<String> sortedGuess = new ArrayList<>(guess);
            for (int i = 0; i < sortedGuess.size(); i++) {
                sortedGuess.set(i, sortedGuess.get(i).toUpperCase());
            }
            Collections.sort(sortedGuess);
            boolean alreadyGuessed = false;
            for (ArrayList<String> prev : previousGuesses) {
                if (prev.equals(sortedGuess)) {
                    alreadyGuessed = true;
                    break;
                }
            }
            if (alreadyGuessed) {
                System.out.println("\nYou have already entered that guess!\nMistakes Remaining: " + rep);
            }
            else {
                previousGuesses.add(sortedGuess);
                String group = game.verifyAndRemove(guess);
                if (group == null) {
                    mistakeCounter--;
                    rep = "";
                    for (int i = 0; i < mistakeCounter; i++) {
                        rep += "● ";
                    }
                    System.out.println();
                    if (game.isOneAway(guess)) {
                        System.out.println("Incorrect, but one away!\nMistakes Remaining: " + rep);
                    } else {
                        System.out.println("Incorrect!\nMistakes Remaining: " + rep);
                    }
                }
                else {
                    groupsFound++;
                    System.out.println();
                    System.out.println("Correct! " + group + " (" + groupsFound + "/4)\nMistakes Remaining: " + rep);
                }
            }
            System.out.println();
            System.out.println();
        }
        if (groupsFound == 4) {
            System.out.println("YAY YOU WON!!!");
        }
        else {
            System.out.println("Game over! You ran out of mistakes.");
        }

        System.out.println("\n--- Answer Key ---");
        for (Map.Entry<String, ArrayList<String>> entry : game.getFullAnswers().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
}
