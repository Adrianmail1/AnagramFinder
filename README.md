import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class AnagramFinder {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java AnagramFinder <filepath>");
            return;
        }
        String filePath = args[0];
        try {
            // Read all lines (words) from the input file.
            List<String> words = Files.readAllLines(Paths.get(filePath));
            Map<String, List<String>> anagramGroups = findAnagrams(words);
            printAnagramGroups(anagramGroups);
        } catch (IOException e) {
            // Handle the case where the file cannot be read.
            System.err.println("Error: Could not read the input file at " + filePath);
            System.err.println("Details: " + e.getMessage());
        }
    }
      private static Map<String, List<String>> findAnagrams(List<String> words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            // Normalize the word to handle case-insensitivity and whitespace.
            String cleanedWord = word.toLowerCase().trim();
            if (cleanedWord.isEmpty()) {
                continue;
            }
            char[] chars = cleanedWord.toCharArray();
            Arrays.sort(chars);
            String sortedWordKey = new String(chars);
            groups.computeIfAbsent(sortedWordKey, k -> new ArrayList<>()).add(word);
        }
        return groups;
    }
    private static void printAnagramGroups(Map<String, List<String>> anagramGroups) {
        // Iterate through the values (lists of words) in the HashMap.
        for (List<String> group : anagramGroups.values()) {
            // Print a group only if it contains more than one word.
            if (group.size() > 1) {
                // Use a String.join to print words on a single line, separated by a space.
                System.out.println(String.join(" ", group));
            }
        }
    }
}
