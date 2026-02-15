
import java.util.*;

/**
 * Quick test runner for development and debugging.
 * Use this to quickly verify your implementations before running full benchmarks.
 */
public class QuickTest {

    public static void main(String[] args) {
        System.out.println("Quick Test - K-mer Finding\n");

        // Small test case for manual verification
        String testDna = "ACGTACGTACGT";
        int k = 4;

        System.out.println("DNA: " + testDna);
        System.out.println("K: " + k);
        System.out.println("Length: " + testDna.length());
        System.out.println();

        // Test HashMap
        System.out.println("=== HashMap Approach ===");
        List<KmerResult> hashMapResults = HashMapKmers.findRepeatedKmers(testDna, k);
        printResults(hashMapResults);

        // Test Sort-Based
        System.out.println("\n=== Sort-Based Approach ===");
        List<KmerResult> sortResults = SortBasedKmers.findRepeatedKmers(testDna, k);
        printResults(sortResults);

        // Test Brute Force
        System.out.println("\n=== Brute Force Approach ===");
        List<KmerResult> bruteResults = BruteForceKmers.findRepeatedKmers(testDna, k);
        printResults(bruteResults);

        // Verify correctness
        System.out.println("\n=== Verification ===");
        boolean match1 = CorrectnessVerifier.compareResults(hashMapResults, sortResults);
        boolean match2 = CorrectnessVerifier.compareResults(hashMapResults, bruteResults);

        System.out.println("HashMap vs Sort: " + (match1 ? "✓ MATCH" : "✗ DIFFER"));
        System.out.println("HashMap vs Brute: " + (match2 ? "✓ MATCH" : "✗ DIFFER"));

        if (match1 && match2) {
            System.out.println("\n✓ All approaches produce identical results!");
        }
    }

    private static void printResults(List<KmerResult> results) {
        if (results.isEmpty()) {
            System.out.println("No repeated k-mers found.");
        } else {
            for (KmerResult result : results) {
                System.out.println(result);
            }
        }
    }
}