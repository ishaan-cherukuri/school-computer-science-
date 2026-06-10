import java.util.ArrayList;

public class CoinCollection {
    private mySet coins;

    public CoinCollection(ArrayList<Coin> x) {
        coins = new mySet();
        int count;
        for (int j = 0; j < x.size(); j++) {
            Coin curr = x.get(j);
            count = 0;
            for (int i = 0; i < j; i++) {
                if (curr.equals(x.get(i))) {
                    count++;
                    break;
                }
            }
            if (count == 0) {
                coins.add(curr);
            }
        }
    }
    public String toString() {
        return "COIN COLLECTION CONTENTS\n" + coins.toString();
    }
}
