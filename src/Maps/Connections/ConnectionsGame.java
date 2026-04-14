package Maps.Connections;

import java.util.*;

public class ConnectionsGame {

    public static class GuessResult {
        public enum Type {
            CORRECT,
            WRONG
        }

        private Type type;
        private String categoryName;
        private boolean oneAway;
        private int mistakesRemaining;

        private GuessResult(Type t, String cat, boolean away, int mistakes) {
            type = t;
            categoryName = cat;
            oneAway = away;
            mistakesRemaining = mistakes;
        }

        public static GuessResult correct(String categoryName, int mistakesRemaining) {
            return new GuessResult(Type.CORRECT, categoryName, false, mistakesRemaining);
        }

        public static GuessResult wrong(boolean oneAway, int mistakesRemaining) {
            return new GuessResult(Type.WRONG, null, oneAway, mistakesRemaining);
        }

        public Type getType() {
            return type;
        }

        public String getCategoryName() {
            return categoryName;
        }

        public boolean isOneAway() {
            return oneAway;
        }

        public int getMistakesRemaining() {
            return mistakesRemaining;
        }

        public boolean isCorrect() {
            return type == Type.CORRECT;
        }
    }

    private Map<String, Set<String>> categoryToWords;
    private Map<String, String> wordToCategory;
    private List<String> remainingWords;
    private Set<String> foundCategories;
    private int strikes;

    public ConnectionsGame(Map<String, Set<String>> categories) {
        categoryToWords = new HashMap<>(categories);
        wordToCategory = new HashMap<>();
        for (Map.Entry<String, Set<String>> e : categories.entrySet()) {
            for (String word : e.getValue()) {
                wordToCategory.put(word.toLowerCase(), e.getKey());
            }
        }
        remainingWords = new ArrayList<>();
        for (Set<String> words : categories.values()) {
            remainingWords.addAll(words);
        }
        foundCategories = new HashSet<>();
        strikes = 0;
        shuffleBoard();
    }

    public void shuffleBoard() {
        Collections.shuffle(remainingWords);
    }

    public void shuffleWords() {
        shuffleBoard();
    }

    public List<String> getDisplayWords() {
        return new ArrayList<>(remainingWords);
    }

    public int getMistakesRemaining() {
        if (4 - strikes < 0) {
            return 0;
        }
        return 4 - strikes;
    }

    public GuessResult submitGuess(List<String> guess) {
        if (guess == null || guess.size() != 4) {
            return GuessResult.wrong(false, getMistakesRemaining());
        }
        Set<String> guessSet = new HashSet<>();
        for (int i = 0; i < 4; i++) {
            guessSet.add(guess.get(i).trim().toLowerCase());
        }
        if (guessSet.size() != 4) {
            return GuessResult.wrong(false, getMistakesRemaining());
        }

        Set<String> remainingLower = new HashSet<>();
        for (int i = 0; i < remainingWords.size(); i++) {
            remainingLower.add(remainingWords.get(i).toLowerCase());
        }
        for (String w : guessSet) {
            if (!wordToCategory.containsKey(w) || !remainingLower.contains(w)) {
                return GuessResult.wrong(false, getMistakesRemaining());
            }
        }

        for (Map.Entry<String, Set<String>> e : categoryToWords.entrySet()) {
            if (!foundCategories.contains(e.getKey())) {
                Set<String> lower = new HashSet<>();
                for (String word : e.getValue()) {
                    lower.add(word.toLowerCase());
                }
                if (lower.equals(guessSet)) {
                    foundCategories.add(e.getKey());
                    for (int i = remainingWords.size() - 1; i >= 0; i--) {
                        if (guessSet.contains(remainingWords.get(i).toLowerCase())) {
                            remainingWords.remove(i);
                        }
                    }
                    return GuessResult.correct(e.getKey(), getMistakesRemaining());
                }
            }
        }

        boolean oneAway = isOneAwayFromACategory(guessSet);
        strikes++;
        return GuessResult.wrong(oneAway, getMistakesRemaining());
    }

    public boolean isOneAwayFromACategory(Set<String> guessLowercase) {
        for (Map.Entry<String, Set<String>> e : categoryToWords.entrySet()) {
            if (!foundCategories.contains(e.getKey())) {
                int match = 0;
                for (String g : guessLowercase) {
                    for (String word : e.getValue()) {
                        if (word.toLowerCase().equals(g)) {
                            match++;
                            break;
                        }
                    }
                }
                if (match == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public String checkGuess(List<String> guess) {
        GuessResult r = submitGuess(guess);
        if (r.isCorrect()) {
            return r.getCategoryName();
        }
        return null;
    }

    public int getStrikes() {
        return strikes;
    }

    public int getMaxStrikes() {
        return 4;
    }

    public Set<String> getFoundCategories() {
        return new HashSet<>(foundCategories);
    }

    public boolean isWin() {
        return foundCategories.size() == 4;
    }

    public boolean isGameOver() {
        return isWin() || strikes >= 4;
    }

    public Collection<String> getAllCategories() {
        return categoryToWords.keySet();
    }
}
