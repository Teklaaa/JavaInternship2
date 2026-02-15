
import java.util.*;

/**
 * Comprehensive benchmark runner that tests all three approaches
 * on all three DNA types with multiple K values as required by the assignment.
 */
public class BenchmarkRunner {

    private static final int WARMUP_RUNS = 3;

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║  K-mer Finding Algorithm Benchmark                           ║");
        System.out.println("║  Assignment 2 - Computer Science in Bioinformatics          ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");

        // Test configurations as per assignment requirements
        int[] sequenceLengths = {10_000, 50_000, 100_000};
        int[] kValues = {10, 50, 200, 500};  // small, medium, large as required

        // Run comprehensive tests
        for (int n : sequenceLengths) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("SEQUENCE LENGTH: " + formatNumber(n));
            System.out.println("=".repeat(80));

            for (int k : kValues) {
                if (k > n / 2) continue; // Skip if k is too large

                System.out.println("\n--- K = " + k + " ---\n");

                // Test all three DNA types
                testDNAType("Uniform Random", DNADataGenerator.generateUniformRandom(n), k, n);
                testDNAType("Highly Repetitive", DNADataGenerator.generateHighlyRepetitive(n), k, n);
                testDNAType("GC-Biased (70%)", DNADataGenerator.generateGCBiased(n), k, n);
            }
        }

        // Special correctness verification test
        System.out.println("\n\n" + "=".repeat(80));
        System.out.println("CORRECTNESS VERIFICATION");
        System.out.println("=".repeat(80));
        runCorrectnessTest();
    }

    private static void testDNAType(String dnaType, String dna, int k, int n) {
        System.out.println("📊 " + dnaType + " DNA:");

        List<KmerResult> hashMapResults = null;
        List<KmerResult> sortResults = null;
        List<KmerResult> bruteResults = null;

        // HashMap approach - always run
        long hashMapTime = benchmark("HashMap", WARMUP_RUNS, () -> {
            return HashMapKmers.findRepeatedKmers(dna, k);
        });
        hashMapResults = HashMapKmers.findRepeatedKmers(dna, k);

        // Sort-based approach - always run
        long sortTime = benchmark("Sort-Based", WARMUP_RUNS, () -> {
            return SortBasedKmers.findRepeatedKmers(dna, k);
        });
        sortResults = SortBasedKmers.findRepeatedKmers(dna, k);

        // Brute force - only for small inputs
        if (n <= 10_000 && k <= 50) {
            long bruteTime = benchmark("Brute Force", WARMUP_RUNS, () -> {
                return BruteForceKmers.findRepeatedKmers(dna, k);
            });
            bruteResults = BruteForceKmers.findRepeatedKmers(dna, k);
        } else {
            System.out.printf("   %-15s: SKIPPED (too slow for N=%d, K=%d)%n",
                    "Brute Force", n, k);
        }

        // Print results summary
        int repeatedKmers = hashMapResults.size();
        System.out.println("   → Found " + repeatedKmers + " repeated k-mers");

        // Compare fastest
        if (bruteResults == null) {
            double speedup = (double) hashMapTime / sortTime;
            if (speedup > 1) {
                System.out.printf("   → Sort-Based is %.2fx faster than HashMap%n", speedup);
            } else {
                System.out.printf("   → HashMap is %.2fx faster than Sort-Based%n", 1/speedup);
            }
        }

        System.out.println();
    }

    private static long benchmark(String name, int warmupRuns, java.util.function.Supplier<List<KmerResult>> algorithm) {
        // Warm-up
        for (int i = 0; i < warmupRuns; i++) {
            algorithm.get();
        }

        // Actual measurement
        System.gc(); // Suggest garbage collection before measurement
        long startTime = System.nanoTime();
        algorithm.get();
        long endTime = System.nanoTime();

        long timeMs = (endTime - startTime) / 1_000_000;
        System.out.printf("   %-15s: %,d ms%n", name, timeMs);

        return timeMs;
    }

    private static void runCorrectnessTest() {
        String testDna = DNADataGenerator.generateUniformRandom(5000);
        int testK = 20;

        System.out.println("Test DNA length: " + testDna.length());
        System.out.println("K value: " + testK);

        // Run all three approaches
        List<KmerResult> hashMapResults = HashMapKmers.findRepeatedKmers(testDna, testK);
        List<KmerResult> sortResults = SortBasedKmers.findRepeatedKmers(testDna, testK);
        List<KmerResult> bruteResults = BruteForceKmers.findRepeatedKmers(testDna, testK);

        // Verify each approach
        boolean hashMapOk = CorrectnessVerifier.verify(testDna, hashMapResults, "HashMap");
        boolean sortOk = CorrectnessVerifier.verify(testDna, sortResults, "Sort-Based");
        boolean bruteOk = CorrectnessVerifier.verify(testDna, bruteResults, "Brute Force");

        // Compare approaches
        System.out.println("\n=== Cross-Approach Comparison ===");
        boolean match1 = CorrectnessVerifier.compareResults(hashMapResults, sortResults);
        System.out.println("HashMap vs Sort-Based: " + (match1 ? "✓ MATCH" : "✗ DIFFER"));

        boolean match2 = CorrectnessVerifier.compareResults(hashMapResults, bruteResults);
        System.out.println("HashMap vs Brute Force: " + (match2 ? "✓ MATCH" : "✗ DIFFER"));

        System.out.println("\n=== Final Verdict ===");
        if (hashMapOk && sortOk && bruteOk && match1 && match2) {
            System.out.println("✓ ALL TESTS PASSED - All approaches produce correct and identical results!");
        } else {
            System.out.println("✗ TESTS FAILED - Please review errors above");
        }
    }

    private static String formatNumber(int num) {
        return String.format("%,d", num);
    }
}