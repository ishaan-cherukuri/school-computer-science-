import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Connections {
    Map<String, ArrayList<String>> answers = new HashMap<>();
    Map<String, ArrayList<String>> fullAnswers = new HashMap<>();

    public Connections(ArrayList<Node> x) {
        String group;
        String word;
        for (Node y: x) {
            group = y.getGroup();
            word = y.getWord();
            if (!answers.containsKey(group)) {
                ArrayList<String> list = new ArrayList<String>();
                list.add(word);
                answers.put(group, list);
            }
            else {
                answers.get(group).add(word);
            }
        }
        for (String g : answers.keySet()) {
            fullAnswers.put(g, new ArrayList<>(answers.get(g)));
        }
    }

    public Map<String, ArrayList<String>> getFullAnswers() {
        return fullAnswers;
    }
    public boolean verify(ArrayList<String> copyX) {
        ArrayList<String> x = new ArrayList<String>();
        for (String token: copyX) {
            x.add(token.toUpperCase());
        }
        Collections.sort(x);

        for (String group: answers.keySet()) {
            ArrayList<String> temp = new ArrayList<String>(answers.get(group));
            Collections.sort(temp);
            if (temp.equals(x)) {
                return true;
            }
        }
        return false;
    }
    public String verifyAndRemove(ArrayList<String> copyX) {
        ArrayList<String> x = new ArrayList<String>();
        for (String token: copyX) {
            x.add(token.toUpperCase());
        }
        Collections.sort(x);

        for (String group: answers.keySet()) {
            ArrayList<String> temp = new ArrayList<String>(answers.get(group));
            Collections.sort(temp);
            if (temp.equals(x)) {
                answers.remove(group);
                return group;
            }
        }
        return null;
    }
    public boolean isAbleToParse(String x) {
        try {
            String[] words = x.split("\\s+");
            return words.length == 4;
        }
        catch (Exception e) {
            return false;
        }

    }
    public ArrayList<String> parse(String x) {
        String[] words = x.split("\\s+");
        ArrayList<String> res = new ArrayList<String>();
        for (String token: words) {
            res.add(token);
        }
        return res;
    }

    public ArrayList<String> shuffle() {
        ArrayList<String> allWords = new ArrayList<String>();
        for (String group : answers.keySet()) {
            allWords.addAll(answers.get(group));
        }
        Collections.shuffle(allWords);
        return allWords;
    }

    public boolean isOneAway(ArrayList<String> copyX) {
        ArrayList<String> x = new ArrayList<String>();
        for (String token : copyX) {
            x.add(token.toUpperCase());
        }
        for (String group : answers.keySet()) {
            ArrayList<String> groupWords = answers.get(group);
            int matchCount = 0;
            for (String word : x) {
                if (groupWords.contains(word)) {
                    matchCount++;
                }
            }
            if (matchCount == 3) {
                return true;
            }
        }
        return false;
    }

}
