import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;


public final class ScoreDatabase {

    private static final File DB_FILE = new File("scores.db");

    private ScoreDatabase() { }

  
    public record Entry(String name, int score, long timestamp) { }

    public static synchronized void saveScore(String name, int score) {
        String safeName = (name == null || name.isBlank()) ? "Player" : name.trim();
        safeName = safeName.replace(",", " ").replace("\n", " ");

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(DB_FILE, true), StandardCharsets.UTF_8))) {
            writer.write(safeName + "," + score + "," + System.currentTimeMillis());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Could not save score: " + e.getMessage());
        }
    }

    public static synchronized List<Entry> loadAll() {
        List<Entry> entries = new ArrayList<>();
        if (!DB_FILE.exists()) return entries;

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(DB_FILE), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",", 3);
                if (parts.length < 2) continue;
                try {
                    String name = parts[0];
                    int score = Integer.parseInt(parts[1].trim());
                    long ts = parts.length > 2 ? Long.parseLong(parts[2].trim()) : 0L;
                    entries.add(new Entry(name, score, ts));
                } catch (NumberFormatException ignored) {
                    // skip malformed line
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read scores: " + e.getMessage());
        }
        return entries;
    }

    public static synchronized List<Entry> topScores(int n) {
        List<Entry> all = loadAll();
        all.sort((a, b) -> Integer.compare(b.score(), a.score()));
        return all.subList(0, Math.min(n, all.size()));
    }
}
