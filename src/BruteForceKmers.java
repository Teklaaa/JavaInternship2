
import java.util.*;

/**
 * Approach A: Brute Force
 * Time Complexity: O((N-K)² * K) ≈ O(N²K)
 *
 * Compares every pair of k-mers using nested loops.
 * WARNING: Only feasible for small N (< 10,000)
 */
public class BruteForceKmers {

    public static List<KmerResult> findRepeatedKmers(String dna, int k) {
        int n = dna.length();

        // Map to track which k-mers we've already processed
        Map<String, List<Integer>> kmerMap = new HashMap<>();

        // For each starting position
        for (int i = 0; i <= n - k; i++) {
            String kmer1 = dna.substring(i, i + k);

            // Skip if we already found this k-mer
            if (kmerMap.containsKey(kmer1)) {
                continue;
            }

            List<Integer> positions = new ArrayList<>();
            positions.add(i);

            // Compare with all subsequent k-mers
            for (int j = i + 1; j <= n - k; j++) {
                String kmer2 = dna.substring(j, j + k);

                // Character-by-character comparison
                if (kmer1.equals(kmer2)) {
                    positions.add(j);
                }
            }

            // Only store if appears at least twice
            if (positions.size() > 1) {
                kmerMap.put(kmer1, positions);
            }
        }

        // Convert to result list
        List<KmerResult> results = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> entry : kmerMap.entrySet()) {
            results.add(new KmerResult(entry.getKey(), entry.getValue()));
        }

        return results;
    }
}