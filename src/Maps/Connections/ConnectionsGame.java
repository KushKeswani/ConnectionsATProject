package Maps.Connections;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Text-based Connections game. Groups of 4 words share a category.
 * Uses Map: category name -> Set of 4 words for O(1) membership and O(1) guess validation.
 */
public class ConnectionsGame {

    /** Category name -> set of 4 words. Set gives order-independent equality for guess check. */
    private final Map<String, Set<String>> categoryToWords;
    /** Word -> category name. Used for quick lookup when revealing and validating words. */
    private final Map<String, String> wordToCategory;
    /** Current words still in play (shuffled order). */
    private List<String> remainingWords;
    /** Categories already correctly guessed. */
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

    /** Shuffle the 16 words for display. */
    public void shuffleWords() {
        Collections.shuffle(remainingWords);
    }

    /** Returns the list of words still in play (in current order). */
    public List<String> getDisplayWords() {
        return new ArrayList<>(remainingWords);
    }

    /**
     * Check if the given 4 words form a valid category.
     * @param guess list of exactly 4 words (order does not matter)
     * @return the category name if correct, or null if wrong
     */
    public String checkGuess(List<String> guess) {
        if (guess == null || guess.size() != 4) return null;
        Set<String> guessSet = guess.stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        if (guessSet.size() != 4) return null; // duplicates

        for (String w : guessSet) {
            if (!wordToCategory.containsKey(w)) return null; // invalid word
            if (!remainingWords.stream().map(String::toLowerCase).collect(Collectors.toList()).contains(w))
                return null; // word already used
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

    /** All category names (for revealing answer at end). */
    public Collection<String> getAllCategories() {
        return categoryToWords.keySet();
    }
}
