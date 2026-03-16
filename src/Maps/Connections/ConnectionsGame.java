package Maps.Connections;

import java.util.*;
import java.util.stream.Collectors;


public class ConnectionsGame {

    private final Map<String, Set<String>> categoryToWords;
    private final Map<String, String> wordToCategory;
    private List<String> remainingWords;
  
    private final Set<String> foundCategories;
    private int strikes;
    private static final int MAX_STRIKES = 4;

    public ConnectionsGame(Map<String, Set<String>> categories) {
        this.categoryToWords = new HashMap<>(categories);
        this.wordToCategory = new HashMap<>();
        for (Map.Entry<String, Set<String>> e : categories.entrySet()) {
            for (String word : e.getValue()) {
                wordToCategory.put(word.toLowerCase(), e.getKey());
            }
        }
        this.remainingWords = new ArrayList<>();
        for (Set<String> words : categories.values()) {
            remainingWords.addAll(words);
        }
        this.foundCategories = new HashSet<>();
        this.strikes = 0;
        shuffleWords();
    }


    public void shuffleWords() {
        Collections.shuffle(remainingWords);
    }

    
    public List<String> getDisplayWords() {
        return new ArrayList<>(remainingWords);
    }


     
    public String checkGuess(List<String> guess) {
        if (guess == null || guess.size() != 4) return null;
        Set<String> guessSet = guess.stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        if (guessSet.size() != 4) return null; 

        for (String w : guessSet) {
            if (!wordToCategory.containsKey(w)) return null; 
            if (!remainingWords.stream().map(String::toLowerCase).collect(Collectors.toList()).contains(w))
                return null; 
        }

        for (Map.Entry<String, Set<String>> e : categoryToWords.entrySet()) {
            if (foundCategories.contains(e.getKey())) continue;
            Set<String> lower = e.getValue().stream().map(String::toLowerCase).collect(Collectors.toSet());
            if (lower.equals(guessSet)) {
                foundCategories.add(e.getKey());
                remainingWords.removeIf(w -> guessSet.contains(w.toLowerCase()));
                return e.getKey();
            }
        }
        strikes++;
        return null;
    }

    public int getStrikes() { return strikes; }
    public int getMaxStrikes() { return MAX_STRIKES; }
    public Set<String> getFoundCategories() { return new HashSet<>(foundCategories); }
    public boolean isWin() { return foundCategories.size() == 4; }
    public boolean isGameOver() { return isWin() || strikes >= MAX_STRIKES; }

    public Collection<String> getAllCategories() {
        return categoryToWords.keySet();
    }
}
