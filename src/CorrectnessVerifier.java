
import java.util.*;

/**
 * Verifies correctness of k-mer finding algorithms
 */
public class CorrectnessVerifier {

    /**
     * Verifies that all reported positions actually match the k-mer
     */
    public static boolean verifyPositions(String dna, List<KmerResult> results) {
        for (KmerResult result : results) {
            String kmer = result.kmer;
            for (int pos : result.positions) {
                String actualKmer = dna.substring(pos, pos + kmer.length());
                if (!actualKmer.equals(kmer)) {
                    System.err.println("ERROR: Position " + pos + " does not match k-mer " + kmer);
                    System.err.println("Expected: " + kmer);
                    System.err.println("Actual: " + actualKmer);
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Verifies that count equals number of positions
     */
    public static boolean verifyCounts(List<KmerResult> results) {
        for (KmerResult result : results) {
            if (result.getCount() != result.positions.size()) {
                System.err.println("ERROR: Count mismatch for k-mer " + result.kmer);
                return false;
            }
        }
        return true;
    }

    /**
     * Compares results from two different approaches
     */
    public static boolean compareResults(List<KmerResult> results1, List<KmerResult> results2) {
        // Convert to maps for easier comparison
        Map<String, Set<Integer>> map1 = toMap(results1);
        Map<String, Set<Integer>> map2 = toMap(results2);

        if (!map1.equals(map2)) {
            System.err.println("ERROR: Results differ between approaches");
            System.err.println("Approach 1 k-mers: " + map1.keySet());
            System.err.println("Approach 2 k-mers: " + map2.keySet());
            return false;
        }

        return true;
    }

    private static Map<String, Set<Integer>> toMap(List<KmerResult> results) {
        Map<String, Set<Integer>> map = new HashMap<>();
        for (KmerResult result : results) {
            map.put(result.kmer, new HashSet<>(result.positions));
        }
        return map;
    }

    /**
     * Comprehensive verification of results
     */
    public static boolean verify(String dna, List<KmerResult> results, String approachName) {
        System.out.println("\n=== Verifying " + approachName + " ===");

        boolean positionsOk = verifyPositions(dna, results);
        System.out.println("Positions match k-mers: " + (positionsOk ? "✓ PASS" : "✗ FAIL"));

        boolean countsOk = verifyCounts(results);
        System.out.println("Counts match positions: " + (countsOk ? "✓ PASS" : "✗ FAIL"));

        boolean allOk = positionsOk && countsOk;
        System.out.println("Overall: " + (allOk ? "✓ PASS" : "✗ FAIL"));

        return allOk;
    }
}