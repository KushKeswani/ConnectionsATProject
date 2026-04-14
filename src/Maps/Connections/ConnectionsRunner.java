package Maps.Connections;

import java.util.*;

import static java.lang.System.out;

public class ConnectionsRunner {

    public static void main(String[] args) {
        Map<String, Set<String>> puzzle = samplePuzzle();
        ConnectionsGame game = new ConnectionsGame(puzzle);
        Scanner in = new Scanner(System.in);

        out.println("Connections — find four words that belong together.");
        out.println("Enter 4 words separated by commas (or spaces). Commands: shuffle | quit");
        out.println();

        while (!game.isGameOver()) {
            printBoard(game);
            out.printf("Mistakes remaining: %d / %d%n%n", game.getMistakesRemaining(), game.getMaxStrikes());
            out.print("Guess (or shuffle/quit): ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                out.println();
            } else {
                String lower = line.toLowerCase(Locale.ROOT);
                if (lower.equals("quit") || lower.equals("q")) {
                    out.println("Goodbye.");
                    return;
                } else if (lower.equals("shuffle") || lower.equals("s")) {
                    game.shuffleBoard();
                    out.println("Board shuffled.\n");
                } else {
                    List<String> guess = parseGuess(line);
                    if (guess.size() != 4) {
                        out.println("Need exactly 4 different words. Try again.\n");
                    } else {
                        ConnectionsGame.GuessResult result = game.submitGuess(guess);
                        if (result.isCorrect()) {
                            out.printf("Correct: %s%n%n", result.getCategoryName());
                            if (game.isWin()) {
                                out.println("You solved Connections!");
                                return;
                            }
                        } else {
                            if (result.isOneAway()) {
                                out.println("One away! Three of those words belong together.");
                            } else {
                                out.println("Not a group.");
                            }
                            out.printf("Mistakes remaining: %d%n%n", result.getMistakesRemaining());
                            if (game.isGameOver()) {
                                out.println("Game over — too many mistakes.");
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private static void printBoard(ConnectionsGame game) {
        List<String> words = game.getDisplayWords();
        int cols = 4;
        for (int i = 0; i < words.size(); i++) {
            out.printf("%-18s", words.get(i));
            if ((i + 1) % cols == 0) {
                out.println();
            }
        }
        if (words.size() % cols != 0) {
            out.println();
        }
        out.println();
    }

    private static List<String> parseGuess(String line) {
        String[] parts = line.split("[,;]+|\\s+");
        List<String> list = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < parts.length; i++) {
            String t = parts[i].trim();
            if (!t.isEmpty()) {
                String key = t.toLowerCase(Locale.ROOT);
                if (seen.add(key)) {
                    list.add(t);
                }
            }
        }
        return list;
    }

    private static Map<String, Set<String>> samplePuzzle() {
        Map<String, Set<String>> m = new LinkedHashMap<>();
        m.put("FISH", new LinkedHashSet<>(Arrays.asList(
                "BASS", "CARP", "PERCH", "TROUT")));
        m.put("COMPUTER PARTS", new LinkedHashSet<>(Arrays.asList(
                "MOUSE", "SCREEN", "DRIVE", "CABLE")));
        m.put("THINGS THAT ARE RED", new LinkedHashSet<>(Arrays.asList(
                "APPLE", "BRICK", "ROSE", "RUBY")));
        m.put("___ BALL", new LinkedHashSet<>(Arrays.asList(
                "CRYSTAL", "FOUL", "GUTTER", "PIN")));
        return m;
    }
}
