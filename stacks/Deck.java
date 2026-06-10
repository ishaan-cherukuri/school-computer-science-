import java.util.Random;
import java.util.Stack;

public class Deck {
    Stack<Card> deck;

    public Deck() {
        deck = new Stack<Card>();
        loadDeck();
    }

    public Stack<Card> getDeck() {
        return deck;
    }

    // Load the stack with 52 cards in order
    public void loadDeck() {
        Card curr = null;
        for (int i = 1; i < 5; i++) {
            for (int j = 2; j < 15; j++) {
                curr = new Card(i, j);
                deck.push(curr);
            }
        }
        
    }

    // Print the stack - for uniformity,
    // make 13 rows in four columns, filling
    // in each row from left to right
    // printing the deck should not empty it so please make a clone
    public String toString() {
        Stack<Card> temp = (Stack<Card>) deck.clone();
        String res = "";

        int count = 0;
        while (!temp.empty()) {
            res += temp.pop().toString() + "  ";
            count++;

            if (count % 4 == 0) {
                res = res.trim() + "\n";
            }
        }
        return res;
    }

    // Return and remove the top card
    public Card deal() {
        return deck.pop();
    }

    // Take the top half of the deck (26 cards) and alternate card by card with
    // the bottom half
    public void bridgeShuffle() {
        Stack<Card> temp_bottem = (Stack<Card>)deck.clone(); 
        Stack<Card> top = new Stack<Card>();
        
        deck.clear();
        for (int i = 0; i < 26; i++) {
            top.push(temp_bottem.pop());
        }
        Stack<Card> bottom = new Stack<Card>();
        while (!temp_bottem.empty()) {
            bottom.push(temp_bottem.pop());
        }
        while (!top.empty()) {
            deck.push(bottom.pop());
            deck.push(top.pop());
        }    
    }

    // Split the deck at a random spot making a new stack of cards with everything up to that spot.
    // Place the remaining cards in a second new stack and place it on top of the first stack to
    // restore the deck.
    // You can use a similar approach to bridge except you would use a random spot rather than the
    // midpoint.
    public void cut() {
        
        Random rand = new Random();
        Stack<Card> temp_bottem = (Stack<Card>)deck.clone(); 
        Stack<Card> top = new Stack<Card>();
        deck.clear();
        int x = rand.nextInt(1, 53);
        for (int i = 0; i < x; i++) {
            top.push(temp_bottem.pop());
        }
        Stack<Card> bottem = new Stack<Card>();
        while (!temp_bottem.empty()) {
            bottem.push(temp_bottem.pop());
        }

        while (!top.empty()) {
            deck.push(top.pop());
        }
        while (!bottem.empty()) {
            deck.push(bottem.pop());
        }
    }

    // Complete a bridge shuffle and then cut the deck. Repeat 7 times
    public void completeShuffle() {
        for (int i = 0; i < 8; i++) {
            bridgeShuffle();
            cut();
        }
    }

    // Reverse the order of the cards in the deck
    public void reverse() {
        Stack<Card> clone = (Stack<Card>)deck.clone();
        Stack<Card> res = new Stack<Card>();
        while (!clone.empty()) {
            res.push(clone.pop());
        }
        deck = res;
    }

    // Given a Stack of cards as an explicit parameter,
    // reverse the order of the cards in the deck
    // Trust me you want it
    public Stack<Card> reverse(Stack<Card> x) {
        Stack<Card> clone = (Stack<Card>)x.clone();
        Stack<Card> res = new Stack<Card>();
        while (!clone.empty()) {
            res.push(clone.pop());
        }
        return res;
    }

    // Combine two decks, one calling the method as the implicit parameter,
    // the other as the explicit parameter
    // Place explicit onto implicit
    public void combineDecks(Stack<Card> other) {
        Stack<Card> clone = (Stack<Card>)other.clone();
        while (!clone.empty()) {
            deck.push(clone.pop());
        }
    }
}