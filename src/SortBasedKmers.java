
import java.util.*;

/**
 * Approach C: Sort-Based
 * Time Complexity: O(N log N) for sorting + O(N) for scanning
 *
 * Generates all k-mers with positions, sorts them lexicographically,
 * then scans adjacent entries to find duplicates.
 *
 * Key advantage: String comparison often stops at first character mismatch,
 * making it faster than hashing for large K values.
 */
public class SortBasedKmers {

    /**
     * Helper class to store k-mer with its position
     */
    private static class KmerPosition {
        String kmer;
        int position;

        KmerPosition(String kmer, int position) {
            this.kmer = kmer;
            this.position = position;
        }
    }

    public static List<KmerResult> findRepeatedKmers(String dna, int k) {
        int n = dna.length();

        // Step 1: Generate all k-mers with their positions
        List<KmerPosition> kmerList = new ArrayList<>(n - k + 1);
        for (int i = 0; i <= n - k; i++) {
            kmerList.add(new KmerPosition(dna.substring(i, i + k), i));
        }

        // Step 2: Sort by k-mer string (lexicographically)
        // This uses Java's efficient TimSort (hybrid merge sort + insertion sort)
        kmerList.sort(Comparator.comparing(kp -> kp.kmer));

        // Step 3: Scan for duplicates (adjacent identical k-mers)
        List<KmerResult> results = new ArrayList<>();
        int i = 0;

        while (i < kmerList.size()) {
            String currentKmer = kmerList.get(i).kmer;
            List<Integer> positions = new ArrayList<>();
            positions.add(kmerList.get(i).position);

            // Find all adjacent entries with the same k-mer
            int j = i + 1;
            while (j < kmerList.size() && kmerList.get(j).kmer.equals(currentKmer)) {
                positions.add(kmerList.get(j).position);
                j++;
            }

            // Only include if appears at least twice
            if (positions.size() > 1) {
                results.add(new KmerResult(currentKmer, positions));
            }

            i = j; // Move to next unique k-mer
        }

        return results;
    }
}