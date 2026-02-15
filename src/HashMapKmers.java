
import java.util.*;

/**
 * Approach B: HashMap Counting
 * Time Complexity: O(N * K) for substring operations + hashing
 *
 * Uses a HashMap to count occurrences and track positions.
 * Note: Hashing cost is NOT truly O(1) - it depends on string length K.
 * Java must process each character to compute the hash code.
 */
public class HashMapKmers {

    public static List<KmerResult> findRepeatedKmers(String dna, int k) {
        int n = dna.length();

        // HashMap: k-mer -> list of positions
        Map<String, List<Integer>> kmerMap = new HashMap<>();

        // Slide window through DNA sequence
        for (int i = 0; i <= n - k; i++) {
            String kmer = dna.substring(i, i + k);

            // Add position to the k-mer's list
            kmerMap.computeIfAbsent(kmer, key -> new ArrayList<>()).add(i);
        }

        // Filter and convert to results (only k-mers appearing >= 2 times)
        List<KmerResult> results = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> entry : kmerMap.entrySet()) {
            if (entry.getValue().size() > 1) {
                results.add(new KmerResult(entry.getKey(), entry.getValue()));
            }
        }

        return results;
    }
}