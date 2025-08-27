import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class AnagramFinder {

    public static void main(String[] args) {
        if (args.length < 1) {

            System.out.println("Usage: java AnagramFinder <input-src/sample.txt>");
            return;
        }

        String fileName = args[0];
        Map<String, List<String>> anagramGroups = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String word;
            while ((word = br.readLine()) != null) {
                word = word.trim();
                if (word.isEmpty()) continue;

                // Create a "key" by sorting characters alphabetically
                char[] chars = word.toCharArray();
                Arrays.sort(chars);
                String key = new String(chars);

                // Add to group
                anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        // Print each group on one line
        for (List<String> group : anagramGroups.values()) {
            System.out.println(String.join(" ", group));
        }
    }
}
