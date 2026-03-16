package Maps.Connections;

import static java.lang.System.*;
import java.util.*;

public class ConnectionsRunner {

    public static void main(String[] args) {
        Map<String, Set<String>> puzzle = createSamplePuzzle();
        ConnectionsGame game = new ConnectionsGame(puzzle);

        out.println("=== CONNECTIONS ===\n");
        out.println("Find four groups of four words that share a connection.");
        out.println("Enter your guess as four words or four numbers (e.g. 1 5 9 13).");
        out.println("You get 4 strikes before the game ends.\n");

        Scanner scan = new Scanner(in);

        while (!game.isGameOver()) {
            List<String> words = game.getDisplayWords();
            printBoard(words);
            out.println("\nStrikes: " + game.getStrikes() + " / " + game.getMaxStrikes());
            if (!game.getFoundCategories().isEmpty()) {
                out.println("Found: " + game.getFoundCategories());
            }
            out.print("Enter 4 words or 4 numbers (1-" + words.size() + "): ");
            String line = scan.nextLine().trim();
            List<String> guess = parseGuess(line, words);
            if (guess == null) {
                out.println("Invalid input. Enter exactly 4 words or 4 numbers.\n");
                continue;
            }
            String category = game.checkGuess(guess);
            if (category != null) {
                out.println("Correct! Category: " + category + "\n");
            } else {
                out.println("Nope. Strike " + game.getStrikes() + " of " + game.getMaxStrikes() + ".\n");
            }
        }

        if (game.isWin()) {
            out.println("You won! All categories found: " + game.getFoundCategories());
        } else {
            out.println("Game over. The categories were:");
            for (String cat : game.getAllCategories()) {
                out.println("  " + cat);
            }
        }
        scan.close();
    }

    private static void printBoard(List<String> words) {
        out.println("Words:");
        for (int i = 0; i < words.size(); i++) {
            out.printf("  %2d. %s%n", i + 1, words.get(i));
        }
    }

   
    private static List<String> parseGuess(String line, List<String> words) {
        if (line == null || line.isEmpty()) return null;
        String[] parts = line.split("\\s+");
        if (parts.length != 4) return null;

        List<String> guess = new ArrayList<>();
        for (String p : parts) {
            p = p.trim();
            if (p.isEmpty()) return null;
            if (p.matches("\\d+")) {
                int idx = Integer.parseInt(p);
                if (idx < 1 || idx > words.size()) return null;
                guess.add(words.get(idx - 1));
            } else {
                String lower = p.toLowerCase();
                String found = null;
                for (String w : words) {
                    if (w.toLowerCase().equals(lower)) {
                        found = w;
                        break;
                    }
                }
                if (found == null) return null;
                guess.add(found);
            }
        }
        return guess;
    }

    private static Map<String, Set<String>> createSamplePuzzle() {
        Map<String, Set<String>> categories = new LinkedHashMap<>();
        categories.put("PRIMARY COLORS", setOf("Red", "Blue", "Yellow", "Green"));
        categories.put("FRUITS", setOf("Apple", "Banana", "Cherry", "Grape"));
        categories.put("FOUR-LEGGED ANIMALS", setOf("Dog", "Cat", "Horse", "Cow"));
        categories.put("WEATHER", setOf("Rain", "Snow", "Wind", "Cloud"));
        return categories;
    }

    private static Set<String> setOf(String... s) {
        return new HashSet<>(Arrays.asList(s));
    }
}
