
import java.util.*;

/**
 * Represents a k-mer and all its positions in the DNA sequence
 */
public class KmerResult {
    public final String kmer;
    public final List<Integer> positions;

    public KmerResult(String kmer, List<Integer> positions) {
        this.kmer = kmer;
        this.positions = new ArrayList<>(positions);
        Collections.sort(this.positions); // Ensure positions are sorted
    }

    public int getCount() {
        return positions.size();
    }

    @Override
    public String toString() {
        return String.format("%s: count=%d, positions=%s",
                kmer, getCount(), positions);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KmerResult)) return false;
        KmerResult that = (KmerResult) o;
        return kmer.equals(that.kmer) && positions.equals(that.positions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kmer, positions);
    }
}