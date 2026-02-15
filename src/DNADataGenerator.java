
import java.util.Random;

/**
 * Generates three types of DNA sequences as required by the assignment:
 * 1. Uniform random DNA
 * 2. Highly repetitive DNA
 * 3. GC-biased DNA
 */
public class DNADataGenerator {

    private static final char[] DNA_BASES = {'A', 'C', 'G', 'T'};
    private static final Random random = new Random(42); // Fixed seed for reproducibility

    /**
     * Generates uniform random DNA with equal probability for each base
     */
    public static String generateUniformRandom(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(DNA_BASES[random.nextInt(4)]);
        }
        return sb.toString();
    }

    /**
     * Generates highly repetitive DNA with repeated patterns
     */
    public static String generateHighlyRepetitive(int length) {
        String[] patterns = {
                "ACGTACGT",
                "GGCCGGCC",
                "ATATATATATAT",
                "CGCGCGCG"
        };

        StringBuilder sb = new StringBuilder(length);
        while (sb.length() < length) {
            String pattern = patterns[random.nextInt(patterns.length)];
            sb.append(pattern);
        }
        return sb.substring(0, length);
    }

    /**
     * Generates GC-biased DNA (70% GC content, 30% AT content)
     */
    public static String generateGCBiased(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            double p = random.nextDouble();
            if (p < 0.35) {
                sb.append('G');
            } else if (p < 0.70) {
                sb.append('C');
            } else if (p < 0.85) {
                sb.append('A');
            } else {
                sb.append('T');
            }
        }
        return sb.toString();
    }
}